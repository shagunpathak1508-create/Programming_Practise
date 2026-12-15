import java.util.*;

public static void main(String args[]) {
    Scanner sc=new Scanner(System.in);


    System.out.println("Enter a number: ");
    int num=sc.nextInt();
    long factorial=1;
    int i=num;

    if(num<0){
        System.out.println("invalid input");
    }

    else{
        for(i=num;i>=2;i--){

        factorial*=i;
    }

    System.out.println("factorial is: "+factorial);
    }

}
