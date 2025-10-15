// ProductManager manages product-related operations for the demo.
public class ProductManager {
    private String name;

    public ProductManager() {
        this.name = "DefaultManager";
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    // Calculates and returns the final price after applying a percentage discount.
    // Example: price=100, percent=15 -> returns 85.00
    public double calculateDiscount(double price, double percent) {
        if (price < 0) throw new IllegalArgumentException("price must be >= 0");
        if (percent < 0 || percent > 100) throw new IllegalArgumentException("percent must be between 0 and 100");
        double discount = price * (percent / 100.0);
        return Math.round((price - discount) * 100.0) / 100.0; // round to 2 decimals
    }

    public static void main(String[] args) {
        ProductManager pm = new ProductManager();
        System.out.println("ProductManager initialized: " + pm.getName());
        // quick demo
        System.out.println("$100 with 15% off => $" + pm.calculateDiscount(100.0, 15.0));
    }
}
