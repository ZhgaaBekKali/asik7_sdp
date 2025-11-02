package Asik7_sdp;

public class WeatherMonitoringApp {
    public static void main(String[] args) {
        WeatherStation weatherStation = new WeatherStation();

        CurrentConditionsDisplay currentDisplay = new CurrentConditionsDisplay(weatherStation);
        StatisticsDisplay statisticsDisplay = new StatisticsDisplay(weatherStation);
        ForecastDisplay forecastDisplay = new ForecastDisplay(weatherStation);

        System.out.println("=== First Measurement ===");
        weatherStation.setMeasurements(25.0f, 65.0f, 1013.0f);

        System.out.println("\n=== Second Measurement ===");
        weatherStation.setMeasurements(27.5f, 70.0f, 1012.0f);

        System.out.println("\n=== Third Measurement ===");
        weatherStation.setMeasurements(23.0f, 90.0f, 1015.0f);
        
        System.out.println("\n=== After removing Statistics Display ===");
        statisticsDisplay.unregister();
        weatherStation.setMeasurements(26.0f, 75.0f, 1014.0f);
    }
}