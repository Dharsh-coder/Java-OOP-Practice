package abstraction;

abstract class SmartDevice{
    abstract void operate();
}
class SmartLight extends SmartDevice{
    @Override
    void operate(){
        System.out.println("Smart Light Turned ON");
    }
} 
public class SmartHome {
    public static void main(String[] args) {
        SmartDevice d1 = new SmartLight();
        d1.operate();
    }
}
