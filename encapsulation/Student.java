package encapsulation;
public class Student{
    private int id;
    private String name;
    private int age;

    public void setId(int id){
        this.id = id;
    }
    public void setName(String name){
        this.name = name;
    }
    public void setAge(int age){
        if(age>=0){
            this.age = age;
        }else{
            System.out.println("Invalid age");
        }
    }
    public int getId(){
        return id;
    }
    public String getName(){
        return name;
    }
    public int getAge(){
        return age;
    }

    public static void main(String[] args) {
        Student s1 = new Student();
        s1.setId(201);
        s1.setName("Dharshini");
        s1.setAge(19);
        System.out.println("ID: "+s1.getId());
        System.out.println("NAME: "+s1.getName());
        System.out.println("AGE: "+s1.getAge());
    }
}