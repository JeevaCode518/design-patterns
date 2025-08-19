package ObserverPattern;

import ObserverPattern.display.CurrentConditionDisplay;
import ObserverPattern.display.StaticsDisplay;

public class Main {
    public static void main(String[] args) {
        System.out.println("Observer Pattern");
        try {
            WeatherData weatherData = new WeatherData();
            CurrentConditionDisplay currentConditionDisplay = new CurrentConditionDisplay(weatherData);
            weatherData.updateMeasureMents(10, 20);

            Thread.sleep(3000);

            weatherData.updateMeasureMents(11, 18);
            StaticsDisplay staticsDisplay = new StaticsDisplay(weatherData);

            Thread.sleep(4000);

            weatherData.updateMeasureMents(15, 22);
            weatherData.removeObserver(currentConditionDisplay);

            Thread.sleep(4000);
            weatherData.updateMeasureMents(18, 12);
        }catch (Exception e){
            System.out.println("Exception");
        }

    }
}
