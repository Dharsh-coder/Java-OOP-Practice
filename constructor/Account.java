package constructor;

public class Account {
    int accNo;
    String name;
    double balance;

    Account(int accNo,String name,double balance){
        this.accNo=accNo;
        this.name=name;
        this.balance=balance;
    }
    
    void deposit(double amount){
        System.out.println("Deposited amount: "+amount);
        balance = balance + amount;
    }

    void withdraw(double amount){
        if(balance>amount){
            System.out.println("Withdrawed amount: "+amount);
            balance = balance - amount;
        }else{
            System.out.println("Insufficient Balance");
        }
        
    }

    void DisplayBalance(){
        System.out.println("your final balance is "+balance);
    }

    public static void main(String[] args) {
        Account p1 = new Account(1020,"Dharshini",3000);
        p1.deposit(25000);
        p1.withdraw(12300);
        p1.DisplayBalance();
    }

}
