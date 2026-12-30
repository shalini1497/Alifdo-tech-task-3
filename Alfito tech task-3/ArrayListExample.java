
import java.util.ArrayList;

public class ArrayListExample {
    public static void main(String[] args) {

        ArrayList<String> students = new ArrayList<>();

        students.add("Shalini");
        students.add("Arun");
        students.add("Ajay");

        System.out.println("Student Details:");

        for (String name : students) {
            System.out.println(name);
        }

        students.remove("Arun");

        System.out.println("\nAfter Removing Arun:");

        for (String name : students) {
            System.out.println(name);
        }
    }
}
