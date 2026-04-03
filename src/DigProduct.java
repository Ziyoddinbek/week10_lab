public class DigProduct extends TaxProduct {
    private String downloadUrl;

    public DigProduct(String name, double price, String downloadUrl) {
        super(name, price);
        this.downloadUrl = downloadUrl;
    }

    @Override
    public void print() {
        double tax = calculateTax();
        double totalPrice = price + tax;
        System.out.printf(
                "Digital Product: %s | Price: $%.2f | Tax: $%.2f | Total: $%.2f | Download URL: %s%n",
                name, price, tax, totalPrice, downloadUrl);
    }
}