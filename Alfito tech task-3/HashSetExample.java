
import java.util.HashSet;

public class HashSetExample {
    public static void main(String[] args) {

        HashSet<String> students = new HashSet<>();

        students.add("Shalini");
        students.add("Arun");
        students.add("Ajay");
        students.add("Shalini");

        System.out.println("Student Names:");
        System.out.println(students);

        System.out.println("\nTotal Students: " + students.size());

        students.remove("Arun");

        System.out.println("\nAfter Removing Arun:");
        System.out.println(students);
    }
}
