package ch2;

import ch2.displays.CurrentConditionsDisplay;
import ch2.displays.ForecastDisplay;
import ch2.displays.HeatIndexDisplay;
import ch2.displays.StatisticsDisplay;

public class WeatherStation {
    public static void main(String[] args) {
        WeatherData wd = new WeatherData();

        CurrentConditionsDisplay currentDisplay = new CurrentConditionsDisplay(wd);
        StatisticsDisplay statisticsDisplay = new StatisticsDisplay(wd);
        ForecastDisplay forecastDisplay = new ForecastDisplay(wd);
        HeatIndexDisplay heatIndexDisplay = new HeatIndexDisplay(wd);

        wd.setMeasurements(80, 65, 30.4f);
        wd.setMeasurements(82, 70, 29.2f);
        wd.setMeasurements(78, 65, 29.2f);


        wd.removeObserver(forecastDisplay);
        wd.setMeasurements(62, 90, 28.1f);
    }
}
