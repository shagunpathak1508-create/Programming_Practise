import java.util.*;

public static void Guessing(){
    Scanner sc=new Scanner(System.in);

    int num;
    num=1+(int)(100*(Math.random()));

    int attempts=5;
    System.out.println("You have "+attempts+" attempts to guess the number!");

    for(int i=0;i<attempts;i++){
        System.out.println("Your Guess: ");

    int guess=sc.nextInt();

        if(guess==num){
            System.out.println("Correct Guess!");
        }
        
        else if(guess<num){
            System.out.println("the number is higher");
        }

        else{
            System.out.println("the number is lower");
        }
    }

    System.out.println("Attempts exhausteddd!!");
    System.out.println("Correct number was: "+num);

}

public static void main(String args[]){
    Guessing();

}