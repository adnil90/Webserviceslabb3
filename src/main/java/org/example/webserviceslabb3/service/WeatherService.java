package org.example.webserviceslabb3.service;

import org.example.webserviceslabb3.model.Forecast;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WeatherService {

    private final List<WeatherProvider> providers;

    public WeatherService(List<WeatherProvider> providers) {
        this.providers = providers;
    }

    public Forecast getOptimalForecast() {
        Forecast best = null;
        for (WeatherProvider provider : providers) {
            Forecast f = provider.getForecast();
            if (f == null) {
                throw new IllegalStateException("Failed to fetch forecast");
            }
            if (best == null || isBetter(f, best)) {
                best = f;
            }
        }
        return best;
    }

    private boolean isBetter(Forecast a, Forecast b) {
        if (a.getTemp() > b.getTemp()) {
            return true;
        }
        if (a.getTemp() == b.getTemp() && a.getHumidity() < b.getHumidity()) {
            return true;
        }
        return false;
    }
}