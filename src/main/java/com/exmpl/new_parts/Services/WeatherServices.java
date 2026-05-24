package com.exmpl.new_parts.Services;

import com.exmpl.new_parts.Model.WeatherModel;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

@Component
public class WeatherServices {

    @Value("${weather.api.key}")
    private String apiKey;

    @Autowired
    private RestTemplate restTemplate;

    private final ObjectMapper mapper = new ObjectMapper();

    public WeatherModel weatherResponse(String region) {

        try {

            String finalApi = UriComponentsBuilder
                    .fromHttpUrl("http://api.weatherstack.com/current")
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

            return mapper.treeToValue(body, WeatherModel.class);

        } catch (RestClientException ex) {

            throw new RuntimeException(
                    "Unable to connect to weather service. Please try again later.");

        } catch (Exception ex) {

            throw new RuntimeException(
                    "Failed to process weather data.");
        }
    }
}