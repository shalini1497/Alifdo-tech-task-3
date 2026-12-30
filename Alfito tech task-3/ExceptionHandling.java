
class InvalidMarksException extends Exception {

    InvalidMarksException(String message) {
        super(message);
    }
}

public class ExceptionHandling {
    public static void main(String[] args) {

        try {
            int a = 10;
            int b = 0;

            int result = a / b;

            System.out.println("Result: " + result);
        }
        catch (ArithmeticException e) {
            System.out.println("Error: Cannot divide by zero!");
        }

        try {
            int marks = 120;

            if (marks < 0 || marks > 100) {
                throw new InvalidMarksException(
                    "Marks must be between 0 and 100!"
                );
            }

            System.out.println("Marks: " + marks);
        }
        catch (InvalidMarksException e) {
            System.out.println("Custom Exception: " + e.getMessage());
        }
    }
}

