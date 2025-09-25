package org.example.webserviceslabb3.controller;

import org.example.webserviceslabb3.model.Forecast;
import org.example.webserviceslabb3.service.WeatherService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ApiController {
    private final WeatherService weather;

    public ApiController(WeatherService weather) {
        this.weather = weather;
    }

    @GetMapping("/api/forecast")
    public Forecast forecast() {
        return weather.getOptimalForecast();
    }
}