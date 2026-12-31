import java.util.ArrayList;

public class Group {
    private String name;
    private ArrayList<Student> students = new ArrayList<>();

    public Group(String name) {
        this.name = name;
    }

    public void addStudent(Student student) {
        students.add(student);
    }

    public void removeStudent(Student student) {
        students.remove(student);
    }

    public void printStudents() {
        System.out.println("Group " + name + ":");
        for (Student student : students) {
            System.out.println("- " + student);
        }
    }
}
