import java.util.ArrayList;

public class DeliveryApp{
    public static void main(String[] args) {
        Address address = new Address("Budh Vihar", "I1/14", "New Delhi");
        OrderBuilder builder = new OrderBuilder("ORD12", "CUS34");
        builder.addItem(new OrderItem("Ice cream", 2, 200))
        .setAddress(address)
        .addTags("Yummy")
        .addCoupon("NEW34", 34)
        .build();
        Order o1 = builder.build();
        // o1.display();
        // System.out.println(o1.finalAmount(100));
        builder.setStrategy(new ExpressDeliveryStrategy());
        Order o2 = builder.build();
        System.out.println(o2.finalAmount(100));

        // Order giftOrder = new OrderDirector().createGiftOrder(
        //     "ORD56", "CUST89", new OrderItem("Cake", 1, 1000), address);

        // giftOrder.display();
    }
}