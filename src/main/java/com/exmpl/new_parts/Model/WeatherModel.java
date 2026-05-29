package com.exmpl.new_parts.Model;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@JsonIgnoreProperties(ignoreUnknown = true)
public class WeatherModel {

    private Location location;
    private Current current;
    
    private Boolean isCached;
    private String cachedTimeAgo;

    @Getter
    @Setter
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Location {
        private String name;
        private String country;
        private String region;

        @JsonProperty("localtime")
        private String localTime;
    }

    @Getter
    @Setter
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Current {
        @JsonProperty("observation_time")
        private String observationTime;
        private Integer temperature;

        @JsonProperty("weather_descriptions")
        private List<String> weatherDescriptions = new ArrayList<>();

        private Integer humidity;
        private Integer feelslike;
        private Integer visibility;

        @JsonProperty("wind_speed")
        private Integer windSpeed;

        @JsonProperty("wind_degree")
        private Integer windDegree;

        @JsonProperty("wind_dir")
        private String windDir;

        private Integer pressure;

        @JsonProperty("cloudcover")
        private Integer cloudcover;

        @JsonProperty("uv_index")
        private Integer uvIndex;

        @JsonProperty("is_day")
        private String isDay;
    }
}
