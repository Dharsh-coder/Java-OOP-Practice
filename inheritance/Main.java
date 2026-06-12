package inheritance;

class Device {
    public void turnon(){
        System.out.println("Device turned ON..");
    }    
}

class SmartWatch extends Device{
    public void showTime(){
        System.out.println("Time is 22:00");
    }
}

public class Main{
    public static void main(String[] args) {
        SmartWatch w1 = new SmartWatch();
        w1.turnon();
        w1.showTime();
    }

}
    
