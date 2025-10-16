package builder;

public class BuilderMain {
    public static void main() {
        GamingPC budgetPC = new GamingPC.Builder("Intel i5", "RTX 4060")
                .setRAM(16)
                .build();

        GamingPC topPC = new GamingPC.Builder("Intel i9", "RTX 5090")
                .setRAM(64)
                .setSSD("2TB")
                .setLiquidCooling(true)
                .setRGBLight(true)
                .build();

        System.out.println("Бюджетная конфигурация: ");
        System.out.println(budgetPC);
        System.out.println("Топовая конфигурация: ");
        System.out.println(topPC);
    }
}
