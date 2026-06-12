package interfaces;
interface RemoteControl {
    void turnOn();    
}
class Television implements RemoteControl{
    @Override
    public void turnOn(){
        System.out.println("TV turned On");
    }
}
public class DeviceControl {
    public static void main(String[] args) {
        Television t1 = new Television();
        t1.turnOn();
    }
}
