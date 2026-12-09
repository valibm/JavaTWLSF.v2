public class Person {
    private String name;
    private byte age;

    public Person(String name, byte age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public byte getAge() {
        return age;
    }

    public void setAge(byte age) {
        this.age = age;
    }

    public void introduce() {
        System.out.println(this.name + " is " + this.age + " years old.");
    }
}
