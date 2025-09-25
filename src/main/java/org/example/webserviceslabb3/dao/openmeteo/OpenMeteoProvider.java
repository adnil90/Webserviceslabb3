package org.example.webserviceslabb3.dao.openmeteo;

import org.example.webserviceslabb3.model.Forecast;
import org.example.webserviceslabb3.model.Source;
import org.example.webserviceslabb3.service.WeatherProvider;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Component
public class OpenMeteoProvider implements WeatherProvider {

    @Value("${weather.open-meteo.url}")
    private String url;

    private final RestTemplate rest = new RestTemplate();
    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm");

    @Override
    public Forecast getForecast() {
        OpenMeteoRoot root = rest.getForObject(url, OpenMeteoRoot.class);

        Hourly hourly = root.getHourly();
        List<String> times = hourly.getTime();
        List<Double> temps = hourly.getTemperature2m();
        List<Integer> hums = hourly.getRelativehumidity2m();

        String timeStr = times.get(24);
        double temp    = temps.get(24);
        int    hum     = hums.get(24);
        LocalDateTime ts = LocalDateTime.parse(timeStr, FORMATTER);

        Forecast f = new Forecast();
        f.setOrigin(Source.OPEN_METEO);
        f.setTemp(temp);
        f.setHumidity(hum);
        f.setTimestamp(ts);
        return f;
    }
}
