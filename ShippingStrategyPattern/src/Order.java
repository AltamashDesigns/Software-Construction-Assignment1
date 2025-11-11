import java.util.List;

public class Order {
    private List<String> lineItems;
    private double total;
    private double totalWeight;
    private Shipping shipping;

    public Order(List<String> lineItems, double total, double totalWeight) {
        this.lineItems = lineItems;
        this.total = total;
        this.totalWeight = totalWeight;
    }

    public double getTotal() {
        return total;
    }

    public double getTotalWeight() {
        return totalWeight;
    }

    public void setShippingType(Shipping shipping) {
        this.shipping = shipping;
    }

    public double getShippingCost() {
        return shipping.getCost(this);
    }

    public String getShippingDate() {
        return shipping.getDate(this);
    }
}
