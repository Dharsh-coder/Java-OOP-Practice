package constructor;

public class Employee {
   int empID;
   String name;
   int salary;

   public Employee(int empID,String name, int salary) {
    this.empID = empID;
    this.name = name;
    this.salary = salary;
        
   }

   void displayDetails() {
      System.out.println("ID: " + empID);
      System.out.println("NAME: " +name);
      System.out.println("Salary: " +salary);
   }

   public static void main(String[] var0) {
      Employee e1 = new Employee(101,"Praveen",70000);
      Employee e2 = new Employee(102,"Dharshini",80000);
      Employee e3 = new Employee(103,"Zara",90000);
      
      e1.displayDetails();
      e2.displayDetails();
      e3.displayDetails();
   }
}
