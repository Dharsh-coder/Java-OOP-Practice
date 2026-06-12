package inheritance;
class Course{
    public String courseName = "java";
    public void displayCourse(){
        System.out.println(courseName);
    }
}
class ProgrammingCourse extends Course{
    public void startCodingPractice(){
        System.out.println("Coding Practice Started..");
    }
}
public class Practise {
    public static void main(String[] args) {
        ProgrammingCourse c1 = new ProgrammingCourse();
        c1.displayCourse();
        c1.startCodingPractice();
        System.out.println(c1.courseName);
    }
    
}
