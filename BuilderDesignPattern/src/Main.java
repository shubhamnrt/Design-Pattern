public class Main {
    public static void main(String[] args) {
        Computer basicLaptop = new Computer.Builder("Intel i5", "8GB")
                .build();

        Computer gamingRig = new Computer.Builder("AMD Ryzen 9 7950X", "32GB DDR5")
                .storage("2TB NVMe SSD")
                .gpu("NVIDIA RTX 4090")
                .operatingSystem("Windows 11")
                .bluetoothEnabled(true)
                .wifiEnabled(true)
                .build();

        Computer workstation = new Computer.Builder("Apple M3 Max", "64GB Unified")
                .storage("4TB SSD")
                .operatingSystem("macOS Sonoma")
                .bluetoothEnabled(true)
                .build();

        System.out.println("Basic Laptop:");
        System.out.println(basicLaptop);
        System.out.println();

        System.out.println("Gaming Rig:");
        System.out.println(gamingRig);
        System.out.println();

        System.out.println("Workstation:");
        System.out.println(workstation);
    }
}
