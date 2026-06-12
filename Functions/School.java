package Functions;
import java.util.Scanner;
public class School {
    
    String passorfail(int mark){
        String r = " ";
        if(mark> 50){
            r = "pass";
        }else{
            r="fail";
        }
        return r;

    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int mark = sc.nextInt();
        School s1 = new School();
        String result = s1.passorfail(mark);
        System.out.println(result);
        sc.close();
    }
}
