interface Strategy{
    double calculateDeliveryFee(double distance);
}

class FreeDeliveryStrategy implements Strategy{
    public double calculateDeliveryFee(double distance){
        return 0;
    }
}

class NormalDeliveryStrategy implements Strategy{
    public double calculateDeliveryFee(double distance){
        return distance * 2;
    }
}
class ExpressDeliveryStrategy implements Strategy{
    public double calculateDeliveryFee(double distance){
        return distance * 4;
    }
}

public class Context {
    private Strategy strategy;
    Context(Strategy strategy){
        this.strategy = strategy;
    }

    public double calcuateFee(double dist){
        return this.strategy.calculateDeliveryFee(dist);
    }

    public void setStrategy(Strategy strategy){
        this.strategy = strategy;
    }
}
