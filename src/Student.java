public class Student {
    private String name;
    private byte  age;
    private double grade;

    public Student (String name, byte age, double grade){
        this.name = name;
        this.age = age;
        if (grade >= 0 && grade <= 100) {
            this.grade = grade;
        } else {
            System.out.println("Invalid grade.");
        }
    }
}
