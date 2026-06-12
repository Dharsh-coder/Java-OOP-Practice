package classAndObjects;

public class StudentDetails{
    int StdID=0;
    String name=" ";
    String department=" ";

    void displayDetails(){
        System.out.println("ID:"+StdID);
        System.out.println("NAME:"+name);
        System.out.println("DEPARTMENT:"+department);
    }
    public static void main(String[] args) {
        StudentDetails s1 = new StudentDetails();
        s1.StdID = 101;
        s1.name = "Dharsh";
        s1.department= "CSE";
        StudentDetails s2 = new StudentDetails();
        s2.StdID = 102;
        s2.name = "Zara";
        s2.department= "CSE";
        s1.displayDetails();
        s2.displayDetails();
    }
}