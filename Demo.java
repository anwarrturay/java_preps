public class Demo {
    static String name;
    String brand;
    double price;

    public void show() {
        System.out.println("Brand: " + brand + "\n" + " name: " + name + "\n" + " price: " + price);
    }

    public static void show1(Demo obj) {
        System.out.println("Brand: " + obj.brand + "\n" + " name: " + name + "\n" + " price: " + obj.price);
    }
}
