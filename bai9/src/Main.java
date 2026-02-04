public class Main {
    public static void main(String[] args) {
        CPU cpu = new CPU("Intel Core i5", 3.2);
        Computer computer = new Computer("Dell Inspiron", cpu);

        computer.displayInfo();
    }
}
