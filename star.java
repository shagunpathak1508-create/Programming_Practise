import java.util.*;

class star{
    int len, bd;
    star(int len,int bd){

    for(int i=0;i<bd;i++){
        for(int j=0;j<len;j++){
            if(i==0||i==bd-1||j==0||j==len-1||i==j){
            System.out.print("*");
        }
    
            else{
                System.out.print(" ");
        }
    }
    System.out.println();
}
}

public static void main(String args[]){

    star s1=new star(5,5);

}
}