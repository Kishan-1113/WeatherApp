package com.exmpl.new_parts.Model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.time.LocalDateTime;

import lombok.Getter;
import lombok.Setter;

@Document(collection = "weather_cache")
@Getter
@Setter
public class CachedWeather {
    @Id
    private String id; // normalized city/region name
    
    private WeatherModel weatherData;
    private LocalDateTime cachedAt;
}
