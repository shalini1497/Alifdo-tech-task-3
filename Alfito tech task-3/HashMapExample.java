
import java.util.HashMap;

public class HashMapExample {
    public static void main(String[] args) {

        HashMap<Integer, String> students = new HashMap<>();

        students.put(101, "Shalini");
        students.put(102, "Arun");
        students.put(103, "Ajay");

        System.out.println("Student Details:");

        for (Integer rollNo : students.keySet()) {
            System.out.println(rollNo + " - " + students.get(rollNo));
        }

        System.out.println("\nStudent with Roll Number 102: "
                + students.get(102));
    }
}

