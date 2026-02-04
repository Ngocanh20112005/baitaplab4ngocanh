public class Diem {
    private int x, y;

    public Diem() {
        this.x = 0;
        this.y = 0;
    }

    public Diem(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public void hienThiDiem() {
        System.out.print("(" + x + ", " + y + ")");
    }
}
