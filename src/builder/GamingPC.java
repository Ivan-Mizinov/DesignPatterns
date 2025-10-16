package builder;

public final class GamingPC {

    private final String CPU;
    private final String GPU;
    private final int RAM;
    private final String SSD;
    private final boolean liquidCooling;
    private final boolean rgbLight;

    private GamingPC(Builder builder) {
        this.CPU = builder.CPU;
        this.GPU = builder.GPU;
        this.RAM = builder.RAM;
        this.SSD = builder.SSD;
        this.liquidCooling = builder.liquidCooling;
        this.rgbLight = builder.rgbLight;
    }

    @Override
    public String toString() {
        return "GamingPC{" +
                "CPU='" + CPU + '\'' +
                ", GPU='" + GPU + '\'' +
                ", RAM=" + RAM +
                ", SSD='" + SSD + '\'' +
                ", liquidCooling=" + liquidCooling +
                ", rgbLight=" + rgbLight +
                '}';
    }

    public static class Builder {
        private String CPU;
        private String GPU;
        private int RAM = 16;
        private String SSD = "512GB";
        private boolean liquidCooling = false;
        private boolean rgbLight = false;

        public Builder(String CPU, String GPU) {
            this.CPU = CPU;
            this.GPU = GPU;
        }

        public Builder setRAM(int ram) {
            this.RAM = ram;
            return this;
        }

        public Builder setSSD(String ssd) {
            this.SSD = ssd;
            return this;
        }

        public Builder setLiquidCooling(boolean liquidCooling) {
            this.liquidCooling = liquidCooling;
            return this;
        }

        public Builder setRGBLight(boolean rgbLight) {
            this.rgbLight = rgbLight;
            return this;
        }

        public GamingPC build() {
            return new GamingPC(this);
        }
    }
}
