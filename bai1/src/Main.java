public class Main {
    public static void main(String[] args) {
        Student s = new Student();
        s.setId("SV01");
        s.setName("Ngoc Anh");
        s.setScore(6.5);

        s.display();
        System.out.println("Pass: " + s.isPass());
    }
}
