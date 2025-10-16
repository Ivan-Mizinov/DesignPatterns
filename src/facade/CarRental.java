package facade;

public class CarRental {
    public boolean book(String carType) {
        System.out.println("Бронируем автомобиль типа " + carType);
        return true;
    }

    public boolean cancel(String carType) {
        System.out.println("Отменяем аренду автомобиля типа " + carType);
        return true;
    }
}
