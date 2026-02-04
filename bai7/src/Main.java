public class Main {
    public static void main(String[] args) {
        Address a = new Address();
        a.street = "123 Le Loi";
        a.city = "HCM";

        Student s = new Student();
        s.id = "SV01";
        s.name = "Ngoc Anh";
        s.address = a;

        s.display();
    }
}
