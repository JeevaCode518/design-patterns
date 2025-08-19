package ObserverPattern.display;

import ObserverPattern.WeatherData;
import ObserverPattern.interfaces.Observer;

public class CurrentConditionDisplay implements Observer {

    private final WeatherData weatherData;
    private int temperature;
    private int humidity;

    public CurrentConditionDisplay(WeatherData weatherData) {
        this.weatherData = weatherData;
        weatherData.addObserver(this);
    }

    @Override
    public void update() {
        temperature = weatherData.getTemperature();
        humidity = weatherData.getHumidity();
        display();
    }

    private void display(){
        System.out.println("CURRENT CONDITION TEMPERATURE : " + temperature + " HUMIDITY : " + humidity);
    }
}
