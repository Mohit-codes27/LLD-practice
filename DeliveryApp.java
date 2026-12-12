import java.util.ArrayList;

public class DeliveryApp{
    public static void main(String[] args) {
        // Address address = new Address("Budh Vihar", "I1/14", "New Delhi");
        // OrderBuilder builder = new OrderBuilder("ORD12", "CUS34");
        // builder.addItem(new OrderItem("Ice cream", 2, 200))
        // .setAddress(address)
        // .addTags("Yummy")
        // .addCoupon("NEW34", 34)
        // .build();
        // Order o1 = builder.build();
        // o1.display();

        // Order giftOrder = new OrderDirector().createGiftOrder(
        //     "ORD56", "CUST89", new OrderItem("Cake", 1, 1000), address);

        // giftOrder.display();

        Context con = new Context(new ExpressDeliveryStrategy());
        System.out.println(con.calcuateFee(100));
    }
}