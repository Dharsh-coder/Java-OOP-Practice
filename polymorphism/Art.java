package polymorphism;
class Shape{
    void draw(){
        System.out.println("Shape is drawn");
    }
}
class Circle extends Shape{
    @Override
    void draw(){
        System.out.println("Circle is Drawn");
    }
} 
public class Art {
    public static void main(String[] args) {
        Shape s1 = new Circle();
        s1.draw();
    }
}
