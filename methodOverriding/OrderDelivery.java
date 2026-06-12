package methodOverriding;
class Delivery{
    void delivery(){
        System.out.println("Order is being Delivered");
    }
}
class ExpressDelivery extends Delivery{
    @Override
    void delivery(){
        System.out.println("Order is delivered within 30 mins");
    }
}
public class OrderDelivery {
    public static void main(String[] args) {
        ExpressDelivery d1 = new ExpressDelivery();
        d1.delivery();
    }
}
