public class Computer {

    private final String cpu;
    private final String ram;
    private final String storage;
    private final String gpu;
    private final String operatingSystem;
    private final boolean bluetoothEnabled;
    private final boolean wifiEnabled;

    private Computer(Builder builder) {
        this.cpu = builder.cpu;
        this.ram = builder.ram;
        this.storage = builder.storage;
        this.gpu = builder.gpu;
        this.operatingSystem = builder.operatingSystem;
        this.bluetoothEnabled = builder.bluetoothEnabled;
        this.wifiEnabled = builder.wifiEnabled;
    }

    @Override
    public String toString() {
        return "Computer {" +
                "\n  cpu='" + cpu + '\'' +
                ",\n  ram='" + ram + '\'' +
                ",\n  storage='" + storage + '\'' +
                ",\n  gpu='" + gpu + '\'' +
                ",\n  operatingSystem='" + operatingSystem + '\'' +
                ",\n  bluetoothEnabled=" + bluetoothEnabled +
                ",\n  wifiEnabled=" + wifiEnabled +
                "\n}";
    }

    public static class Builder {

        private final String cpu;
        private final String ram;

        private String storage = "256GB SSD";
        private String gpu = "Integrated";
        private String operatingSystem = "Linux";
        private boolean bluetoothEnabled = false;
        private boolean wifiEnabled = true;

        public Builder(String cpu, String ram) {
            if (cpu == null || cpu.isEmpty()) {
                throw new IllegalArgumentException("CPU is required");
            }
            if (ram == null || ram.isEmpty()) {
                throw new IllegalArgumentException("RAM is required");
            }
            this.cpu = cpu;
            this.ram = ram;
        }

        public Builder storage(String storage) {
            this.storage = storage;
            return this;
        }

        public Builder gpu(String gpu) {
            this.gpu = gpu;
            return this;
        }

        public Builder operatingSystem(String operatingSystem) {
            this.operatingSystem = operatingSystem;
            return this;
        }

        public Builder bluetoothEnabled(boolean enabled) {
            this.bluetoothEnabled = enabled;
            return this;
        }

        public Builder wifiEnabled(boolean enabled) {
            this.wifiEnabled = enabled;
            return this;
        }

        public Computer build() {
            return new Computer(this);
        }
    }
}
