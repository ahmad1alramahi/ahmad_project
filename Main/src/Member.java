
public class Member extends Person {

    private int age;

    public Member() {
        super();
        age = 0;
    }

    public Member(String name, int age) {
        super(name);
        this.age = age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public int getAge() {
        return age;
    }

    public String toString() {
        return "\fMember - " + super.toString() + ", Age: " + age;
    }
}
