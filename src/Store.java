public class Store {
    public static void main(String[] args) {
        Printable[] items = {
                new Product("Notebook", 5.99),
                new TaxProduct("Headphones", 49.99),
                new DigProduct("E-Book", 14.99, "https://download.com/ebook"),
                new Product("Pen", 1.50),
                new TaxProduct("Keyboard", 29.99),
                new DigProduct("Software License", 99.99, "https://download.com/software")
        };

        double totalTax = 0.0;

        System.out.println("Store Items:");
        for (Printable item : items) {
            item.print();

            if (item instanceof Tacable) {
                totalTax += ((Tacable) item).calculateTax();
            }
        }

        System.out.printf("%nTotal tax collected across the store: $%.2f%n", totalTax);
    }
}