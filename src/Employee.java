public abstract class Employee {
    protected String name;
    protected String id;

    public Employee(String name, String id) {
        this.name = name;
        this.id = id;
    }

    public abstract double calculateMonthlySalary() throws InvalidSalaryException;

    public double printPaySlip() {
        try {
            double salary = calculateMonthlySalary();
            System.out.printf("Employee: %s | ID: %s | Monthly Salary: $%.2f%n", name, id, salary);
            return salary;
        } catch (InvalidSalaryException e) {
            System.out.printf("Employee: %s | ID: %s | Error: %s%n", name, id, e.getMessage());
            return 0;
        }
    }

    public String getName() {
        return name;
    }

    public String getId() {
        return id;
    }
}