package org.example.webserviceslabb3.dao.met;

import org.example.webserviceslabb3.model.Forecast;
import org.example.webserviceslabb3.model.Source;
import org.example.webserviceslabb3.service.WeatherProvider;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.util.List;

@Component
public class MetProvider implements WeatherProvider {

    @Value("${weather.met.url}")
    private String url;

    @Value("${weather.met.user-agent}")
    private String userAgent;

    private final RestTemplate rest = new RestTemplate();

    @Override
    public Forecast getForecast() {
        HttpHeaders headers = new HttpHeaders();
        headers.set(HttpHeaders.USER_AGENT, userAgent);
        HttpEntity<Void> entity = new HttpEntity<>(headers);

        ResponseEntity<MetRoot> resp = rest.exchange(
                url,
                HttpMethod.GET,
                entity,
                MetRoot.class
        );
        MetRoot root = resp.getBody();
        List<Timeseries> series = root.getProperties().getTimeseries();
        Timeseries slot = series.get(24);

        double t = slot.getData().getInstant().getDetails().getAirTemperature();
        int h = slot.getData().getInstant().getDetails().getRelativeHumidity().intValue();
        OffsetDateTime odt = OffsetDateTime.parse(slot.getTime());
        LocalDateTime ts = odt.toLocalDateTime();

        Forecast f = new Forecast();
        f.setOrigin(Source.MET);
        f.setTemp(t);
        f.setHumidity(h);
        f.setTimestamp(ts);
        return f;
    }
}
