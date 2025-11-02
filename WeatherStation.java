package Asik7_sdp;

import java.util.ArrayList;
import java.util.List;

public class WeatherStation implements WeatherSubject {
    private final List<WeatherObserver> observers;
    private WeatherData weatherData;

    public WeatherStation() {
        this.observers = new ArrayList<>();
        this.weatherData = new WeatherData(0.0f, 0.0f, 0.0f);
    }

    @Override
    public void registerObserver(WeatherObserver observer) {
        if (!observers.contains(observer)) {
            observers.add(observer);
        }
    }

    @Override
    public void removeObserver(WeatherObserver observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers() {
        for (WeatherObserver observer : observers) {
            observer.update(weatherData);
        }
    }

    public void setMeasurements(float temperature, float humidity, float pressure) {
        this.weatherData = new WeatherData(temperature, humidity, pressure);
        measurementsChanged();
    }

    private void measurementsChanged() {
        notifyObservers();
    }

    public WeatherData getWeatherData() {
        return weatherData;
    }
}