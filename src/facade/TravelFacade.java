package facade;

public class TravelFacade {
    private FlightBooking flightBooking = new FlightBooking();
    private HotelBooking hotelBooking = new HotelBooking();
    private CarRental carRental = new CarRental();

    public boolean planTrip(String flightNumber, String hotelName, String carType) {
        try {
            if (!flightBooking.book(flightNumber)) return false;
            if (!hotelBooking.book(hotelName)) return false;
            if (!carRental.book(carType)) return false;

            System.out.println("Путешествие забронировано!");
            return true;
        } catch (Exception e) {
            cancelTrip(flightNumber, hotelName, carType);
            return false;
        }
    }

    public void cancelTrip(String flightNumber, String hotelName, String carType) {
        flightBooking.cancel(flightNumber);
        hotelBooking.cancel(hotelName);
        carRental.cancel(carType);
        System.out.println("Бронирование путешествия отменено.");
    }
}
