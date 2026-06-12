package Functions;
import java.util.Scanner;
public class Find {
    void evenorodd(int num){
       if(num%2==0){
        System.out.println("Even");
       }else{
        System.out.println("Odd");
       }

    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        Find f1 = new Find();
        f1.evenorodd(n);
        sc.close();
    }
}
