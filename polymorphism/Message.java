package polymorphism;
class Notification{
    void send(){
        System.out.println("Notification sent");
    }
}
class EmailNotification extends Notification{
    @Override
    void send(){
        System.out.println("email sent ");
    }
} 
public class Message {
    public static void main(String[] args) {
        Notification e1 = new EmailNotification();
        e1.send();
    }
}
