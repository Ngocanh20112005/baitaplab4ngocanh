public class ClassRoom {
    private String className;
    private Teacher teacher;

    // Constructor 1: chỉ có tên lớp
    public ClassRoom(String className) {
        this.className = className;
        this.teacher = null;
    }

    // Constructor 2: đầy đủ
    public ClassRoom(String className, Teacher teacher) {
        this.className = className;
        this.teacher = teacher;
    }

    public void display() {
        System.out.println("Tên lớp: " + className);
        if (teacher != null) {
            System.out.println("Giáo viên: " + teacher.getName());
            System.out.println("Chuyên môn: " + teacher.getSpecialization());
        } else {
            System.out.println("Chưa có giáo viên phụ trách");
        }
    }
}
