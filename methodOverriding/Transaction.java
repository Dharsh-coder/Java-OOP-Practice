package methodOverriding;
class Payment{
    void processPayment(){
        System.out.println("Payment via Bank");
    }
}
class UPI extends Payment{
    @Override
    void processPayment(){
        System.out.println("Payment via UPI ");
    }
}   
public class Transaction {
    public static void main(String[] args) {
        UPI p1 = new UPI();
        p1.processPayment();
    }    
}
