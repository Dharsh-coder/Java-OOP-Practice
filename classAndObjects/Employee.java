package classAndObjects;

public class Employee {
    int empID=0;
    String name = " ";
    int salary = 0;

    void displayDetails(){
        System.out.println("ID: "+ empID);
        System.out.println("NAME: "+ name);
        System.out.println("Annual Salary: "+ salary*12);
    }
    
    public static void main(String[] args) {
        Employee e1 = new Employee();
        e1.empID=201;
        e1.name="Praveen";
        e1.salary=50000;
        e1.displayDetails();
        Employee e2 = new Employee();
        e2.empID=202;
        e2.name="Dharshini";
        e2.salary=70000;
        e2.displayDetails();
    }
}
