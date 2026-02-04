public class MyDate {
    int year, month, day;

    // setMonth bằng số
    public boolean setMonth(int m) {
        if (m >= 1 && m <= 12) {
            month = m;
            System.out.println("Thang (int) = " + month);
            return true;
        }
        System.out.println("Thang khong hop le (int)");
        return false;
    }

    // setMonth bằng chuỗi
    public boolean setMonth(String s) {
        if (s.equalsIgnoreCase("September")) {
            month = 9;
            System.out.println("Thang (String) = " + month);
            return true;
        }
        System.out.println("Thang khong hop le(String)");
        return false;
    }
}
