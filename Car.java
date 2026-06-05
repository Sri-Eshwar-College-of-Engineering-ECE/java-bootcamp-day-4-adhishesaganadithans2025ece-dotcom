package student;

public class Car {
	String brand;
    double price;
    static String company = "ABC Motors";
    Car(String brand, double price) {
        this.brand = brand;
        this.price = price;
    }
    void display() {
        System.out.println("Company: " + company);
        System.out.println("Brand: " + brand);
        System.out.println("Price: " + price);
        System.out.println();
    }
    public static void main(String[] args) {
        Car car = new Car("Honda", 800000);
        
        car.display();
        
    }

}
