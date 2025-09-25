package org.example.webserviceslabb3.controller;

import org.example.webserviceslabb3.model.Forecast;
import org.example.webserviceslabb3.service.WeatherService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class WebController {
    private final WeatherService weather;

    public WebController(WeatherService weather) {
        this.weather = weather;
    }

    @GetMapping("/forecast")
    public String page(Model model) {
        Forecast f = weather.getOptimalForecast();
        model.addAttribute("forecast", f);
        return "forecastpage";
    }
}