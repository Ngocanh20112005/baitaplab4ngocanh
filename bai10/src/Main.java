public class Main {
    public static void main(String[] args) {
        Teacher gv = new Teacher("Nguyễn Văn A", "Lập trình Java");

        ClassRoom lop1 = new ClassRoom("CNTT K20", gv);
        ClassRoom lop2 = new ClassRoom("CNTT K21");

        lop1.display();
        System.out.println("-----");
        lop2.display();
    }
}
