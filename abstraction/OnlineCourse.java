package abstraction;
abstract class Course{
    abstract void startCourse();
}
class JavaCourse extends Course{
    @Override
    void startCourse(){
        System.out.println("Java Course Started");
    }
}
public class OnlineCourse {
    public static void main(String[] args) {
        Course c1 = new JavaCourse();
        c1.startCourse();
    }
}
