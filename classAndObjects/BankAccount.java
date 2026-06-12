package classAndObjects;

public class BankAccount {
    int accNo = 0;
    String name = " ";
    double balance = 1000.0;
    
    void deposit(double amount){
        System.out.println("Deposited amount: "+amount);
        balance = balance + amount;
    }

    void withdraw(double amount){
        System.out.println("Withdrawed amount: "+amount);
        balance = balance - amount;
    }

    void DisplayBalance(){
        System.out.println("your final balance is "+balance);
    }

    public static void main(String[] args) {
        BankAccount p1 = new BankAccount();
        p1.deposit(5000);
        p1.withdraw(3000);
        p1.DisplayBalance();
    }

}
