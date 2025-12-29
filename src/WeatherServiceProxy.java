public class WeatherServiceProxy implements WeatherService {

    private RealWeatherService realService;
    private WeatherData cache;
    private long lastUpdateTime;
    private static final long CACHE_LIFETIME = 5000; // 5 секунд

    public WeatherServiceProxy(RealWeatherService realService) {
        this.realService = realService;
    }

    @Override
    public WeatherData getWeatherData() {
        long currentTime = System.currentTimeMillis();

        if (cache == null || currentTime - lastUpdateTime > CACHE_LIFETIME) {
            System.out.println("Кеш застарів. Оновлення з джерела...");
            cache = realService.getWeatherData();
            lastUpdateTime = currentTime;
        } else {
            System.out.println("Повернення даних з кешу");
        }

        return cache;
    }
}
