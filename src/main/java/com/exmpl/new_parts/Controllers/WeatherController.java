package com.exmpl.new_parts.Controllers;

import java.net.URI;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.exmpl.new_parts.Model.WeatherModel;
import com.exmpl.new_parts.Services.WeatherServices;

@RestController
@RequestMapping("/weather")
public class WeatherController {
    @Autowired
    WeatherServices weatherServices;

    @GetMapping
    public ResponseEntity<Void> weatherBase() {
        return ResponseEntity.status(HttpStatus.FOUND)
                .location(URI.create("/weather/region.html"))
                .build();
    }

    @GetMapping("/api/{region}")
    public ResponseEntity<WeatherModel> weatherApi(@PathVariable String region) {
        WeatherModel response = weatherServices.weatherResponse(region);
        if (response == null || response.getCurrent() == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{region}")
    public ResponseEntity<Void> weatherPage(@PathVariable String region) {
        String encoded = URLEncoder.encode(region, StandardCharsets.UTF_8);
        return ResponseEntity.status(HttpStatus.FOUND)
                .location(URI.create("/weather/region.html?city=" + encoded))
                .build();
    }
}
