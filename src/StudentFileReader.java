import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class StudentFileReader {
    public static void main(String[] args) {
        File file = new File("students.txt");
        int count = 0;

        try (Scanner scanner = new Scanner(file)) {
            System.out.printf("%-20s %-10s %-20s%n", "Name", "GPA", "Major");
            System.out.println("__________________________________________");

            while (scanner.hasNext()) {
                String firstName = scanner.next();
                String lastName = scanner.next();
                double gpa = scanner.nextDouble();
                String major = scanner.next();

                String fullName = firstName + " " + lastName;
                System.out.printf("%-20s %-10.2f %-20s%n", fullName, gpa, major);
                count++;
            }

            System.out.println("Total students: " + count);
        } catch (FileNotFoundException e) {
            System.out.println("Error: students.txt was not found.");
        }
    }
}