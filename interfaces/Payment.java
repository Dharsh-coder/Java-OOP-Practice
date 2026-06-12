package interfaces;
interface PaymentGateway {
    void makePayment();    
}
class CreditCardPayment implements PaymentGateway{
    @Override
    public void makePayment(){
        System.out.println("Payment made using Credit card");
    }
}
public class Payment {
    public static void main(String[] args) {
        CreditCardPayment p1 = new CreditCardPayment();
        p1.makePayment();
    }
}
