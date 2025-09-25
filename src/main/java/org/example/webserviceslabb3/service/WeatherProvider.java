package org.example.webserviceslabb3.service;

import org.example.webserviceslabb3.model.Forecast;

public interface WeatherProvider {
    Forecast getForecast();
}
