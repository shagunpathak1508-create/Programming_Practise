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
        if(wdr<=balance && wdr>0){
            return balance-=wdr;
        }
        else{
            return balance;
        }
        
    }

    void displayBalance(){
        System.out.println(balance);
    }
     void displayMenu(){
        System.out.println("TRANSACTIONS:");
        System.out.println("1.DISPLAY BALANCE");
        System.out.println("2.WITHDRAW");
        System.out.println("3.DEPOSIT");
        System.out.println("4.Exit");

    }
  
        
    
    public static  void main(String args[]){

        BankBalance b1=new BankBalance(50000);
        int option=0;
    while(option!=4){
       b1.displayMenu();

        Scanner sc=new Scanner(System.in);
        option=sc.nextInt();

        if(option==1){
            b1.displayBalance();

        }
        else if(option==2){
            System.out.println("Enter Amount:");
            b1.withdraw(sc.nextInt());

            System.out.println("Current balance:");
            b1.displayBalance();
        
        }
        else if(option==3){
            System.out.println("Enter Amount:");
            b1.deposit(sc.nextInt());
            
            System.out.println("Current balance:");
            b1.displayBalance();
        
        }
        else if(option==4){
            System.out.println("Thank You");

        }
        else{
            System.out.println("Invalid choice");
        }
        }

    }
}
