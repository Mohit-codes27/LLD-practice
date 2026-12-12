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
