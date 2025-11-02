package Asik7_sdp;

public class ForecastDisplay implements WeatherObserver {
    private float lastPressure;
    private String forecast;
    private final WeatherSubject weatherSubject;

    public ForecastDisplay(WeatherSubject weatherSubject) {
        this.lastPressure = 29.92f;
        this.forecast = "More of the same";
        this.weatherSubject = weatherSubject;
        weatherSubject.registerObserver(this);
    }

    @Override
    public void update(WeatherData weatherData) {
        float currentPressure = weatherData.getPressure();

        if (currentPressure > lastPressure) {
            forecast = "Improving weather on the way!";
        } else if (currentPressure == lastPressure) {
            forecast = "More of the same";
        } else {
            forecast = "Watch out for cooler, rainy weather";
        }

        lastPressure = currentPressure;
        display();
    }

    public void display() {
        System.out.println("Forecast: " + forecast);
    }

    public void unregister() {
        weatherSubject.removeObserver(this);
    }
}