import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        Order order = new Order(Arrays.asList("Item1", "Item2"), 120.0, 5.0);

        order.setShippingType(new Ground());
        System.out.println("Ground Shipping:");
        System.out.println("Cost: $" + order.getShippingCost());
        System.out.println("Delivery: " + order.getShippingDate());

        order.setShippingType(new Air());
        System.out.println("\nAir Shipping:");
        System.out.println("Cost: $" + order.getShippingCost());
        System.out.println("Delivery: " + order.getShippingDate());
    }
}
