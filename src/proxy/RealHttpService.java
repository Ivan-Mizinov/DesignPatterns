package proxy;

public class RealHttpService implements HttpService {
    @Override
    public String get(String url) {
        try {
            System.out.println("Выполняем запрос к " + url);
            Thread.sleep(1000);
            return "Получены данные с " + url;
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
