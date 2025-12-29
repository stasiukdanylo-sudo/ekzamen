public class RealWeatherService implements WeatherService {

    private WeatherStation station;

    public RealWeatherService(WeatherStation station) {
        this.station = station;
    }

    @Override
    public WeatherData getWeatherData() {
        return station.getWeatherData();
    }
}
