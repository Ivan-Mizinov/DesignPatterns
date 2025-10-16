package bridge;

public class BridgeMain {
    public static void main(String[] args) {
        Shape redCircle = new Circle(new Red());
        Shape blueSquare = new Square(new Blue());
        Shape greenCircle = new Circle(new Green());

        redCircle.draw();
        blueSquare.draw();
        greenCircle.draw();
    }
}
