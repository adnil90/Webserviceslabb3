package org.example.webserviceslabb3.model;

import java.time.LocalDateTime;

public class Forecast {
    private Source origin;
    private double temp;
    private int humidity;
    private LocalDateTime timestamp;

    public Source getOrigin() {
        return origin;
    }

    public void setOrigin(Source origin) {
        this.origin = origin;
    }

    public double getTemp() {
        return temp;
    }

    public void setTemp(double temp) {
        this.temp = temp;
    }

    public int getHumidity() {
        return humidity;
    }

    public void setHumidity(int humidity) {
        this.humidity = humidity;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }
}

