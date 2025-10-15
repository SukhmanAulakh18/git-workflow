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

    public static void main(String[] args) {
        ProductManager pm = new ProductManager();
        System.out.println("ProductManager initialized: " + pm.getName());
    }
}
