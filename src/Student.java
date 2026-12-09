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

    public void study() {
        System.out.println(this.name + " is studying." );
    }

    public void introduce() {
        System.out.println(this.name + " is " + this.age + " years old.");
    }

    public void displayGrade () {
        System.out.println(this.name + "'s grade is " + this.grade);
    }
}
