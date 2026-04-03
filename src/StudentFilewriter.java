import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class StudentFilewriter {
    public static void main(String[] args) {
        File file = new File("students.txt");

        if (file.exists()) {
            System.out.println("Warning: students.txt already exists and will be overwritten.");
        }

        try (PrintWriter writer = new PrintWriter(new FileWriter(file))) {
            writer.println("Mirmaqsud Sharipov 3.33 Cybersecurity");
            writer.println("Abdulaziz Madaminov 2.76 Cybersecurity");
            writer.println("Asadbek Toxirov 3.03 Cybersecurity");
            writer.println("Matzon Abdumalikov 2.34 Cybersecurity");
            writer.println("Shaxzod Erkinov 3.09 Cybersecurity");

            System.out.println("File written successfully.");
        } catch (IOException e) {
            System.out.println("Error writing file: " + e.getMessage());
        }
    }
}