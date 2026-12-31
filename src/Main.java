public class Main {
    public static void main(String[] args) {
        System.out.println("=== Inheritance ===");
        Person person = new Person("Askar", 40);
        Student aida = new Student("Aida", 18, 3.6);
        person.introduce();
        aida.introduce();

        System.out.println("\n=== Composition ===");
        Laptop laptop = new Laptop("Lenovo", "Ryzen 5", 6);
        laptop.turnOn();

        System.out.println("\n=== Aggregation ===");
        Student timur = new Student("Timur", 19, 3.2);
        Group group = new Group("SE-2605");
        group.addStudent(aida);
        group.addStudent(timur);
        group.printStudents();

        group.removeStudent(timur);
        System.out.println("After removing Timur:");
        group.printStudents();
        System.out.println("Timur still exists: " + timur);
    }
}
