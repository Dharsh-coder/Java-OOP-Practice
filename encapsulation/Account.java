package encapsulation;

public class Account {
    private int accNo;
    private String name;
    private double balance;

    public void setAccNo(int accNo){
        this.accNo=accNo;
    }

    public void setName(String name){
        this.name=name;
    }
    
    public void setBalance(double balance){
        if(balance>=0){
            this.balance=balance;
        }else{
            System.out.println("Invalid amount");
        }
    }
    void deposit(double amount){
        System.out.println("Deposited amount: "+amount);
        balance = balance + amount;
    }

    void withdraw(double amount){
        if(balance>=amount){
            System.out.println("Withdrawed amount: "+amount);
            balance = balance - amount;
        }else{
            System.out.println("Insufficient Balance");
        }
        
    }

    public double getBalance(){
        return balance;
    }
    public static void main(String[] args) {
        Account p1 = new Account();
        p1.setAccNo(1030);
        p1.setName("Dharshini");
        p1.setBalance(2500);
        
        p1.deposit(25000);
        p1.withdraw(12300);
        System.out.println("Final balance: "+ p1.getBalance());
    }

}
