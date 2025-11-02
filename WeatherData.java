package Asik7_sdp;

public final class WeatherData {
    private final float temperature;
    private final float humidity;
    private final float pressure;

    public WeatherData(float temperature, float humidity, float pressure) {
        this.temperature = temperature;
        this.humidity = humidity;
        this.pressure = pressure;
    }

    public float getTemperature() { return temperature; }
    public float getHumidity() { return humidity; }
    public float getPressure() { return pressure; }

    @Override
    public String toString() {
        return String.format("Temperature: %.1f°C, Humidity: %.1f%%, Pressure: %.1f hPa",
                temperature, humidity, pressure);
    }
}