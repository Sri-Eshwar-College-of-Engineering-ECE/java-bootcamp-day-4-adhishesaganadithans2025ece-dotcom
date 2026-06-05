package student;

public class Product {
	int productId;
    String productName;
  
    Product(int productId, String productName) {
        this.productId = productId;
        this.productName = productName;
    }

    void display() {
        System.out.println("Product ID: " + productId);
        System.out.println("Product Name: " + productName);
    }

    public static void main(String[] args) {
        Product product = new Product(101, "Laptop");

        product.display();
        System.out.println();
    
    }

}
