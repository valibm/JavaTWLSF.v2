public class Teacher extends Person {
    private String subject;

    public Teacher(String name, byte age, String subject) {
        super(name, age);
        this.subject = subject;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public void teach() {
        System.out.println(super.getName() + " is teaching " + this.subject + "." );
    }
}
