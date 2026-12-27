import java.util.*;
public class BankBalance {
    private double balance=0.0;
    
    BankBalance(double balance){
        this.balance=balance;

    }

    double deposit(double dep){
        if(dep>0){
            return balance+=dep;
        }
        else{
            return balance;
        }
    }

    double withdraw(double wdr){
        if(wdr<balance){
            return balance-=wdr;
        }
        else{
            return balance;
        }
        
    }

    void displayBalance(){
        System.out.println(balance);
    }
    
    public static  void main(String args[]){
        System.out.println("TRANSACTIONS:");
        System.out.println("1.DISPLAY BALANCE");
        System.out.println("2.WITHDRAW");
        System.out.println("3.DEPOSIT");


        BankBalance b1=new BankBalance(50000);

        Scanner sc=new Scanner(System.in);
        int option=sc.nextInt();

        if(option==1){
            b1.displayBalance();

        }
        else if(option==2){
            b1.withdraw(500);
            System.out.println("balance:");
            b1.displayBalance();
        
        }
        else if(option==3){
            b1.deposit(-1000);
            System.out.println("balance:");
            b1.displayBalance();
        
        }
        else{
            System.out.println("Invalid choice");
        }
        }
}
