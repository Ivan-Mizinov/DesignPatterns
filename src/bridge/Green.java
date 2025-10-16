package bridge;

public class Green extends Color {
    @Override
    public void apply(String shape) {
        System.out.println("Зелёный " + shape);
    }
}
