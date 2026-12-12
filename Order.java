import java.util.*;

class Order {
    private final String custId;
    private final String orderId;
    private final List<OrderItem> items;
    private final Address address;
    private final String couponCode;
    private final double discount;
    private final List<String> tags;
    private final boolean giftWrap;
    private final Strategy deliveryStrategy;

    Order(OrderBuilder builder) {
        this.custId = builder.custId;
        this.orderId = builder.orderId;
        this.items = List.copyOf(builder.items);
        this.address = builder.address;
        this.couponCode = builder.couponCode;
        this.discount = builder.discount;
        this.tags = List.copyOf(builder.tags);
        this.giftWrap = builder.giftWrap;
        this.deliveryStrategy = builder.deliveryStrategy;
    }

    public double totalAmount() {
        int total = 0;
        for (OrderItem item : items) {
            int quantity = item.quantity;
            double price = item.price;
            total += quantity * price;
        }
        total -= total * discount / 100;
        return total;
    }

    public double deliveryFee(double dist) {
        return this.deliveryStrategy.calculateDeliveryFee(dist);
    }

    public double finalAmount(double dist){
        return totalAmount() + deliveryFee(dist);
    }

    public void display() {
        System.out.println("Customer No. " + custId + "'s Order " + orderId + " is ready. Please pay your bill of "
                + totalAmount() + ". You got a discount of " + discount + " on your coupon code.");
    }
}

class OrderBuilder {
    String custId;
    String orderId;
    Address address;

    OrderBuilder(String orderId, String custId) {
        this.custId = custId;
        this.orderId = orderId;
    }

    List<OrderItem> items = new ArrayList<>();

    public OrderBuilder addItem(OrderItem item) {
        items.add(item);
        return this;
    }

    public OrderBuilder addItems(List<OrderItem> items) {
        this.items.addAll(items);
        return this;
    }

    public OrderBuilder setAddress(Address address) {
        this.address = address;
        return this;
    }

    double discount = 0;
    String couponCode;

    public OrderBuilder addCoupon(String coupon, double discount) {
        this.couponCode = coupon;
        this.discount = discount;
        return this;
    }

    Set<String> tags = new HashSet<>();

    public OrderBuilder addTags(String tag) {
        this.tags.add(tag);
        return this;
    }

    boolean giftWrap = false;

    public OrderBuilder forGift() {
        giftWrap = true;
        return this;
    }

    Strategy deliveryStrategy = new NormalDeliveryStrategy();

    

    public OrderBuilder setStrategy(Strategy strategy) {
        this.deliveryStrategy = strategy;
        return this;
    }

    public Order build() {

        if (orderId == null || orderId.isBlank()) {
            throw new IllegalStateException("Order ID required");
        }

        if (custId == null || custId.isBlank()) {
            throw new IllegalStateException("Customer ID required");
        }

        if (items.isEmpty()) {
            throw new IllegalStateException("Order must have items");
        }

        if (address == null) {
            throw new IllegalStateException("Address required");
        }

        if (discount < 0 || discount > 100) {
            throw new IllegalStateException("Invalid discount");
        }

        if (discount > 0 && (couponCode == null || couponCode.isBlank())) {
            throw new IllegalStateException("Valid coupon required");
        }

        return new Order(this);
    }
}

class OrderDirector {
    public static Order createGiftOrder(
            String orderId,
            String custId,
            OrderItem item,
            Address address) {
        return new OrderBuilder(orderId, custId)
                .addItem(item)
                .setAddress(address)
                .forGift()
                .addTags("GIFT")
                .addTags("SPECIAL")
                .build();
    }
}