package facade;

public class FacadeMain {
    public static void main(String[] args) {
        TravelFacade facade = new TravelFacade();

        boolean travel = facade.planTrip(
                "SU123",
                "SomeHotel",
                "SomeKindOfCar"
        );

        System.out.println();

        System.out.println("!! Отпуск не подтверждён руководством !!");
        facade.cancelTrip(
                "SU123",
                "SomeHotel",
                "SomeKindOfCar"
        );

    }
}
