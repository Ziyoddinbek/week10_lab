import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Date;

public class FileLogger {

    public static void writeLog(String filename, String message) {
        PrintWriter writer = null;

        try {
            writer = new PrintWriter(new FileWriter(filename, true));

            // Write message with timestamp
            writer.println(new Date() + " - " + message);

            // Simulate an error after writing
            throw new RuntimeException("Simulated write error");

        } catch (IOException e) {
            System.out.println("IO Error: " + e.getMessage());
        } finally {
            if (writer != null) {
                writer.close();
                System.out.println("Logger closed.");
            }
        }
    }

    public static void main(String[] args) {
        try {
            writeLog("log.txt", "This is a test log message.");
        } catch (RuntimeException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}