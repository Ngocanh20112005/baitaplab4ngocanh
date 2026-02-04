public class Student {
    String id;
    String name;
    Address address;

    public void display() {
        System.out.println(id + " - " + name);
        System.out.println(address.street + ", " + address.city);
    }
}
