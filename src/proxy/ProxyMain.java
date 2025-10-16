package proxy;

public class ProxyMain {
    public static void main() {
        HttpService realService = new RealHttpService();
        HttpService service = new CachingProxy(realService);

        long startTime = System.currentTimeMillis();
        System.out.println(service.get("https://example.com"));
        System.out.println("Первый запрос занял: " + (System.currentTimeMillis() - startTime) + " ms");

        startTime = System.currentTimeMillis();
        System.out.println(service.get("https://example.com"));
        System.out.println("Второй запрос занял: " + (System.currentTimeMillis() - startTime) + " ms");

    }
}
