public class Main {
    public static void main(String[] args) {
        Diem d1 = new Diem(0, 0);
        Diem d2 = new Diem(4, 0);
        Diem d3 = new Diem(4, 3);
        Diem d4 = new Diem(0, 3);

        TuGiac tg = new TuGiac(d1, d2, d3, d4);
        tg.hienThiTuGiac();
    }
}