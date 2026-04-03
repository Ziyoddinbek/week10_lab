import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class Payroll {
    public static void main(String[] args) {
        Employee[] employees = {
                new FullTimeEmployee("Mirma Sharipov", "250186", 72000),
                new PartTimeEmployee("Abdu Madaminov", "25xxxx", 20, 80),
                new ComissionEmployee("Matzon", "25xxxxx", 2000, 5000, 0.10),
                new FullTimeEmployee("Asad Taxirov", "25xxxx", -50000), // invalid
                new ComissionEmployee("Shahzod Erkinov", "25xxxx", 1500, 8000, 0.15)
        };

        double totalPayroll = 0;

        System.out.println("Payroll Summary:");
        for (Employee employee : employees) {
            totalPayroll += employee.printPaySlip();
        }

        System.out.printf("%nTotal valid monthly payroll: $%.2f%n", totalPayroll);

        try (PrintWriter writer = new PrintWriter(new FileWriter("payroll_report.txt"))) {
            writer.println("Payroll Report");
            writer.println("==============");

            for (Employee employee : employees) {
                double salary = employee.printPaySlip();
                if (salary > 0) {
                    writer.printf("Employee: %s | ID: %s | Monthly Salary: $%.2f%n",
                            employee.getName(), employee.getId(), salary);
                } else {
                    writer.printf("Employee: %s | ID: %s | Invalid salary data%n",
                            employee.getName(), employee.getId());
                }
            }

            writer.printf("%nTotal valid monthly payroll: $%.2f%n", totalPayroll);
            System.out.println("Payroll report written to payroll_report.txt");
        } catch (IOException e) {
            System.out.println("Error writing payroll report: " + e.getMessage());
        }
    }
}