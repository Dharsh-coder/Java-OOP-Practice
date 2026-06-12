
package encapsulation;
public class Employee{
    private int id;
    private String name;
    private int salary;

    public void setId(int id){
        this.id = id;
    }
    public void setName(String name){
        this.name = name;
    }
    public void setSalary(int salary){
        if(salary>=0){
            this.salary = salary;
        }else{
            System.out.println("Should be greater than 0");
        }
    }
    public int getId(){
        return id;
    }
    public String getName(){
        return name;
    }
    public int getSalary(){
        return salary;
    }

    public static void main(String[] args) {
        Employee s1 = new Employee();
        s1.setId(201);
        s1.setName("Dharshini");
        s1.setSalary(90000);
        System.out.println("ID: "+s1.getId());
        System.out.println("NAME: "+s1.getName());
        System.out.println("Salary: "+s1.getSalary());
    }
}