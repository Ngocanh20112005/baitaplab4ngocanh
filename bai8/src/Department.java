public class Department {
    private String deptName;
    private Employee employee;

    public Department(String deptName, Employee employee) {
        this.deptName = deptName;
        this.employee = employee;
    }

    public void display() {
        System.out.println("Phòng ban: " + deptName);
        System.out.println("Nhân viên:");
        System.out.println("  ID: " + employee.getId());
        System.out.println("  Tên: " + employee.getName());
    }
}
