package ObserverPattern.display;

import ObserverPattern.WeatherData;
import ObserverPattern.interfaces.Observer;

public class StaticsDisplay implements Observer {
    private final WeatherData weatherData;
    private int temperature;
    private int humidity;

    public StaticsDisplay(WeatherData weatherData) {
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
        System.out.println("Weather : "+ temperature + " humidity " + humidity);
    }
}
