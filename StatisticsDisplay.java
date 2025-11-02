package Asik7_sdp;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class StatisticsDisplay implements WeatherObserver {
    private final List<Float> temperatureReadings;
    private float maxTemperature;
    private float minTemperature;
    private float avgTemperature;
    private final WeatherSubject weatherSubject;

    public StatisticsDisplay(WeatherSubject weatherSubject) {
        this.temperatureReadings = new ArrayList<>();
        this.weatherSubject = weatherSubject;
        weatherSubject.registerObserver(this);
    }

    @Override
    public void update(WeatherData weatherData) {
        float currentTemp = weatherData.getTemperature();
        temperatureReadings.add(currentTemp);
        calculateStatistics();
        display();
    }

    private void calculateStatistics() {
        if (temperatureReadings.isEmpty()) return;

        maxTemperature = Collections.max(temperatureReadings);
        minTemperature = Collections.min(temperatureReadings);
        avgTemperature = (float) temperatureReadings.stream()
                .mapToDouble(Float::doubleValue)
                .average()
                .orElse(0.0);
    }

    public void display() {
        System.out.printf("Temperature Stats - Avg: %.1f°C, Max: %.1f°C, Min: %.1f°C%n",
                avgTemperature, maxTemperature, minTemperature);
    }

    public void unregister() {
        weatherSubject.removeObserver(this);
    }
}