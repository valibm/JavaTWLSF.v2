public class Student2 extends Person {
    private int studentID;

    public Student2(String name, byte age, int studentID) {
        super(name, age);
        this.studentID = studentID;
    }

    public int getStudentID() {
        return studentID;
    }

    public void setStudentID(int studentID) {
        this.studentID = studentID;
    }

    public void study() {
        System.out.println(super.getName() + " is studying.");
    }
}
