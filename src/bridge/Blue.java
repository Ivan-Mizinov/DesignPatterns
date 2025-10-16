package bridge;

public class Blue extends Color {
    @Override
    public void apply(String shape) {
        System.out.println("Синий " + shape);
    }
}
