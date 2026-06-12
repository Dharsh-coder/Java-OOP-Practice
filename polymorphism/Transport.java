package polymorphism;
class Vehicle{
    void move(){
        System.out.println("Vehicle is moving");
    }
}
class Car extends Vehicle{
    @Override
    void move(){
        System.out.println("Car is moving");
    }
} 
public class Transport {
    public static void main(String[] args) {
        Vehicle v1 = new Car();
        v1.move();
    }
}
