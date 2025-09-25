package org.example.webserviceslabb3.dao.smhi;

import org.example.webserviceslabb3.model.Forecast;
import org.example.webserviceslabb3.model.Source;
import org.example.webserviceslabb3.service.WeatherProvider;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;


import java.time.LocalDateTime;
import java.time.OffsetDateTime;

@Component
public class SmhiProvider implements WeatherProvider {

    @Value("${weather.smhi.url}")
    private String url;

    private final RestTemplate rest = new RestTemplate();

    @Override
    public Forecast getForecast() {
        SmhiRoot root = rest.getForObject(url, SmhiRoot.class);
        TimeSeries slot = root.getTimeSeries().get(24);

        double temp = 0.0;
        int humidity = 0;
        for (Parameter p : slot.getParameters()) {
            if ("t".equals(p.getName())) {
                temp = p.getValues().get(0);
            } else if ("r".equals(p.getName())) {
                humidity = p.getValues().get(0).intValue();
            }
        }

        OffsetDateTime odt = OffsetDateTime.parse(slot.getValidTime());
        LocalDateTime ts = odt.toLocalDateTime();

        Forecast f = new Forecast();
        f.setOrigin(Source.SMHI);
        f.setTemp(temp);
        f.setHumidity(humidity);
        f.setTimestamp(ts);
        return f;
    }
}