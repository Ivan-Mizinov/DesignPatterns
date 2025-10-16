package facade;

public class FlightBooking {
    public boolean book(String flightNumber) {
        System.out.println("Бронируем авиабилет " + flightNumber);
        return true;
    }

    public boolean cancel(String flightNumber) {
        System.out.println("Отменяем авиабилет " + flightNumber);
        return true;
    }
}
