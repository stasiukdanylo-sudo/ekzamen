public class Main {
    public static void main(String[] args) throws InterruptedException {

        WeatherStation station = new WeatherStation();

        Observer client1 = new WeatherClient("Клієнт 1");
        Observer client2 = new WeatherClient("Клієнт 2");

        station.addObserver(client1);
        station.addObserver(client2);

        RealWeatherService realService = new RealWeatherService(station);
        WeatherService proxy = new WeatherServiceProxy(realService);

        station.setWeatherData(new WeatherData(22.5, 60));

        System.out.println(proxy.getWeatherData());
        Thread.sleep(2000);
        System.out.println(proxy.getWeatherData());

        Thread.sleep(4000);
        station.setWeatherData(new WeatherData(25.0, 55));
        System.out.println(proxy.getWeatherData());
    }
}
