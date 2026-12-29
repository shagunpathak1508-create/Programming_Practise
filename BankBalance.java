import java.util.*;
public class BankBalance {
    private double balance=0.0;
    
    BankBalance(double balance){
        this.balance=balance;

    }

    boolean deposit(double dep){
        if(dep>0){
            balance+=dep;
            return true;
        }
        else{
            return false;
        }
    }

    boolean withdraw(double wdr){
        if(wdr<=balance && wdr>0){
            balance-=wdr;
            return true;
        }
        else{
            return false;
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
        double amount;
    while(option!=4){
       b1.displayMenu();

        Scanner sc=new Scanner(System.in);
        option=sc.nextInt();

        if(option==1){
            b1.displayBalance();

        }
        else if(option==2){
            System.out.println("Enter Amount:");
            amount=sc.nextDouble();

             if(b1.withdraw(amount)==true){
                System.out.println("Success!");
             }
             else{
                System.out.println("Failed!");
             }
        }
        else if(option==3){
            System.out.println("Enter Amount:");
            amount=sc.nextDouble();

            if(b1.deposit(amount)==true){
                System.out.println("Success!");
            }
            else{
                System.out.println("Failed!");
            }
        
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
