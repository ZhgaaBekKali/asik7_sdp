package Asik7_sdp;

public class CurrentConditionsDisplay implements WeatherObserver {
    private float temperature;
    private float humidity;
    private final WeatherSubject weatherSubject;

    public CurrentConditionsDisplay(WeatherSubject weatherSubject) {
        this.weatherSubject = weatherSubject;
        weatherSubject.registerObserver(this);
    }

    @Override
    public void update(WeatherData weatherData) {
        this.temperature = weatherData.getTemperature();
        this.humidity = weatherData.getHumidity();
        display();
    }

    public void display() {
        System.out.printf("Current conditions: %.1f°C and %.1f%% humidity%n",
                temperature, humidity);
    }

    public void unregister() {
        weatherSubject.removeObserver(this);
    }
}