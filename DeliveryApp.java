import java.util.ArrayList;

public class DeliveryApp{
    public static void main(String[] args) {
        Address address = new Address("Budh Vihar", "I1/14", "New Delhi");
        OrderBuilder builder = new OrderBuilder("ORD12", "CUS34");
        builder.addItem(new OrderItem("Ice cream", 2, 200))
        .setAddress(address)
        .addTags("Yummy")
        .addCoupon("NEW34", 34);
        // builder.setDistance(100.0);
        Order o1 = builder.build();
        // o1.display();

        OrderBuilder builder2 = new OrderBuilder("ORD45", "CUST78");
        Order o2 = builder2.addItem(new OrderItem("Cake", 1, 1000))
        .setAddress(address)
        .addTags("Decorate")
        .addCoupon("BIRTH50", 50)
        .setDistance(250.0)
        .build();

        o2.display();

        // Order giftOrder = new OrderDirector().createGiftOrder(
        //     "ORD56", "CUST89", new OrderItem("Cake", 1, 1000), address);

        // giftOrder.display();
    }
}