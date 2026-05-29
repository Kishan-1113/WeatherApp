package com.exmpl.new_parts.Services;

import com.exmpl.new_parts.Model.WeatherModel;
import com.exmpl.new_parts.Model.CachedWeather;
import com.exmpl.new_parts.Repository.WeatherCacheRepository;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpStatusCodeException;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class WeatherServices {

    @Value("${weather.api.key:}")
    private String apiKey;

    @Value("${weather.api.url:http://api.weatherstack.com/current}")
    private String weatherApiUrl;

    private final RestTemplate restTemplate;
    private final WeatherCacheRepository cacheRepository;
    private final ObjectMapper mapper = new ObjectMapper();

    public WeatherServices(RestTemplate restTemplate, WeatherCacheRepository cacheRepository) {
        this.restTemplate = restTemplate;
        this.cacheRepository = cacheRepository;
    }

    public WeatherModel weatherResponse(String region) {
        if (region == null || region.trim().isEmpty()) {
            throw new RuntimeException("Region cannot be empty.");
        }
        if (apiKey == null || apiKey.isBlank()) {
            throw new RuntimeException(
                    "Weather API key is not configured. Set WEATHER_API_KEY in the environment or .env file.");
        }

        String cacheId = region.trim().toLowerCase();
        Optional<CachedWeather> cachedResult = Optional.empty();

        // 1. Check MongoDB cache first
        try {
            cachedResult = cacheRepository.findById(cacheId);
            if (cachedResult.isPresent()) {
                CachedWeather cache = cachedResult.get();
                Duration cacheAge = Duration.between(cache.getCachedAt(), LocalDateTime.now());
                if (cacheAge.toMinutes() < 15) { // fresh cache (15 min threshold)
                    WeatherModel data = cache.getWeatherData();
                    if (data != null) {
                        data.setIsCached(true);
                        long ageMin = cacheAge.toMinutes();
                        long ageSec = cacheAge.getSeconds() % 60;
                        data.setCachedTimeAgo(ageMin > 0 ? ageMin + "m " + ageSec + "s ago" : ageSec + "s ago");
                        return data;
                    }
                }
            }
        } catch (Exception e) {
            // Ignore DB read errors to prevent crashing when DB is offline
        }

        // 2. Fetch from Weatherstack API
        try {
            String finalApi = UriComponentsBuilder
                    .fromHttpUrl(weatherApiUrl)
                    .queryParam("access_key", apiKey)
                    .queryParam("query", region.trim())
                    .toUriString();

            ResponseEntity<JsonNode> response = restTemplate.exchange(
                    finalApi,
                    HttpMethod.GET,
                    null,
                    JsonNode.class);

            JsonNode body = response.getBody();

            if (body == null) {
                throw new RuntimeException(
                        "Weather service returned empty response");
            }

            if (body.has("error")) {
                String errorMessage = body.path("error")
                        .path("info")
                        .asText();
                throw new RuntimeException(
                        "Weather API Error : " + errorMessage);
            }

            WeatherModel freshData = mapper.treeToValue(body, WeatherModel.class);
            if (freshData != null) {
                freshData.setIsCached(false);
                // 3. Save to MongoDB cache asynchronously or synchronously (wrapped in
                // try-catch)
                try {
                    CachedWeather toCache = new CachedWeather();
                    toCache.setId(cacheId);
                    toCache.setWeatherData(freshData);
                    toCache.setCachedAt(LocalDateTime.now());
                    cacheRepository.save(toCache);
                } catch (Exception e) {
                    // Ignore DB write errors
                }
            }
            return freshData;

        } catch (Exception ex) {
            // 4. Try to recover using expired cache as fallback
            if (cachedResult != null && cachedResult.isPresent()) {
                try {
                    CachedWeather cache = cachedResult.get();
                    Duration cacheAge = Duration.between(cache.getCachedAt(), LocalDateTime.now());
                    WeatherModel data = cache.getWeatherData();
                    if (data != null) {
                        data.setIsCached(true);
                        long ageHours = cacheAge.toHours();
                        long ageMin = cacheAge.toMinutes() % 60;
                        String timeAgo;
                        if (ageHours > 0) {
                            timeAgo = ageHours + "h " + ageMin + "m ago (fallback)";
                        } else {
                            timeAgo = ageMin + "m ago (fallback)";
                        }
                        data.setCachedTimeAgo(timeAgo);
                        return data;
                    }
                } catch (Exception e) {
                    // Ignore
                }
            }

            // 5. If no cache fallback exists, rethrow appropriate error
            if (ex instanceof org.springframework.web.client.HttpStatusCodeException) {
                org.springframework.web.client.HttpStatusCodeException hsce = (org.springframework.web.client.HttpStatusCodeException) ex;
                String responseBody = hsce.getResponseBodyAsString();
                try {
                    JsonNode errBody = mapper.readTree(responseBody);
                    if (errBody.has("error")) {
                        String errorMessage = errBody.path("error").path("info").asText();
                        throw new RuntimeException("Weather API Error : " + errorMessage);
                    }
                } catch (RuntimeException rex) {
                    throw rex;
                } catch (Exception e) {
                    // Ignore
                }
                throw new RuntimeException("Weather service error: " + hsce.getStatusText());
            } else if (ex instanceof RestClientException) {
                throw new RuntimeException("Unable to connect to weather service. Please try again later.");
            } else if (ex instanceof RuntimeException) {
                throw (RuntimeException) ex;
            } else {
                throw new RuntimeException("Failed to process weather data.");
            }
        }
    }
}