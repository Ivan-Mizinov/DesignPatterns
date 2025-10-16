package bridge;

public class Red extends Color{
    @Override
    public void apply(String shape) {
        System.out.println("Красный " + shape);
    }
}
