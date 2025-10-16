package facade;

public class HotelBooking {
    public boolean book(String hotelName) {
        System.out.println("Бронируем отель " + hotelName);
        return true;
    }

    public boolean cancel(String hotelName) {
        System.out.println("Отменяем бронь отеля " + hotelName);
        return true;
    }
}
