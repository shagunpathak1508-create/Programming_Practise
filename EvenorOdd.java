public static void main(String args[]){

    int[] a1={2,3,4,5,6,8,10};
    int n;
    int count_even=0;
    int count_odd=0;

    for(int i=0;i<a1.length;i++){
        n=a1[i];

        if(n%2==0){
            count_even+=1;
        }
        else{
            count_odd+=1;
        }
    }
    System.out.println("even numbers count: "+count_even);
    System.out.println("odd numbers count: "+count_odd);

}


