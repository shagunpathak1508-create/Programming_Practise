class check{
    static void checker(int a){
        if(a<=0){
            System.out.println("Invalid input"); 
        }
        else if(a%2==0){
            System.out.println("Number is even");
        }
        else{
            System.out.println("Number is Odd"); 
        }
}
 public static void main(String args[]){
    check c1=new check();

    checker(-4);

 }
}
   



