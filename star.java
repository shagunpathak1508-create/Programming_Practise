import java.util.*;

public static void main(String args[]){
    Scanner sc=new Scanner(System.in);

    System.out.print("Enter breadth:");
    int bd=sc.nextInt();

    System.out.print("Enter length: ");
    int len=sc.nextInt();

    for(int i=0;i<bd;i++){
        for(int j=0;j<len;j++){
            if(i==0||i==bd-1||j==0||j==len-1){
            System.out.print("*");
        }
    
            else{
                System.out.print(" ");
        }
    }
    System.out.println();
}
  
}