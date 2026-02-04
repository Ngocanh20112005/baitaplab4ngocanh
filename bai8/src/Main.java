public class Main {
    public static void main(String[] args) {
        Employee emp = new Employee(1, "Nguyễn Văn A");
        Department dept = new Department("IT", emp);

        dept.display();
    }
}
