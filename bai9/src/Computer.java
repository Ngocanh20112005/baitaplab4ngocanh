public class Computer {
    private String model;
    private CPU cpu;

    public Computer(String model, CPU cpu) {
        this.model = model;
        this.cpu = cpu;
    }

    public void displayInfo() {
        System.out.println("Model máy: " + model);
        System.out.println("CPU:");
        System.out.println("  Hãng: " + cpu.getBrand());
        System.out.println("  Tốc độ: " + cpu.getSpeed() + " GHz");
    }
}
