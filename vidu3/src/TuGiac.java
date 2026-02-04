public class TuGiac {
    private Diem d1, d2, d3, d4;

    public TuGiac(Diem d1, Diem d2, Diem d3, Diem d4) {
        this.d1 = d1;
        this.d2 = d2;
        this.d3 = d3;
        this.d4 = d4;
    }

    public void hienThiTuGiac() {
        d1.hienThiDiem();
        System.out.print(" ");
        d2.hienThiDiem();
        System.out.print(" ");
        d3.hienThiDiem();
        System.out.print(" ");
        d4.hienThiDiem();
    }
}
