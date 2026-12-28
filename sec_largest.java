public static void main(String args[]) {
    int[] arr={-5, -2, -10};


    int largest=Integer.MIN_VALUE;
    int sec_largest=Integer.MIN_VALUE;

    for(int i=0;i<arr.length;i++){
        if(arr[i]>largest){
            sec_largest=largest;
            largest=arr[i];
        
        }
        else if(arr[i]==largest){
            largest=largest;
        }
    }

    if(sec_largest>Integer.MIN_VALUE){
        System.out.println(sec_largest);

    }
    else{
        System.out.println("NO SECOND LARGEST DISTINCT ELEMENT");
    }
}
