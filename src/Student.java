public class Student extends Person {
    private double gpa;

    public Student(String name, int age, double gpa) {
        super(name, age);
        this.gpa = gpa;
    }

    public double getGpa() {
        return gpa;
    }

    @Override
    public void introduce() {
        super.introduce();
        System.out.println("I am a student, my GPA is " + gpa + ".");
    }

    @Override
    public String toString() {
        return super.toString() + ", GPA " + gpa;
    }
}
