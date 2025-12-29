import java.util.ArrayList;
import java.util.List;

public class WeatherStation implements Subject {

    private WeatherData weatherData;
    private List<Observer> observers = new ArrayList<>();

    public void setWeatherData(WeatherData data) {
        this.weatherData = data;
        notifyObservers();
    }

    public WeatherData getWeatherData() {
        return weatherData;
    }

    @Override
    public void addObserver(Observer observer) {
        observers.add(observer);
    }

    @Override
    public void removeObserver(Observer observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers() {
        for (Observer observer : observers) {
            observer.update(weatherData);
        }
    }
}
