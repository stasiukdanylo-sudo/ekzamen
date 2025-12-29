public class WeatherClient implements Observer {

    private String name;

    public WeatherClient(String name) {
        this.name = name;
    }

    @Override
    public void update(WeatherData data) {
        System.out.println(name + " отримав оновлення: " + data);
    }
}
