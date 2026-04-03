public class TaxProduct extends Product implements Tacable {

    public TaxProduct(String name, double price) {
        super(name, price);
    }

    @Override
    public double calculateTax() {
        return price * TAX_RATE;
    }

    @Override
    public void print() {
        double tax = calculateTax();
        double totalPrice = price + tax;
        System.out.printf("Taxable Product: %s | Price: $%.2f | Tax: $%.2f | Total: $%.2f%n",
                name, price, tax, totalPrice);
    }
}