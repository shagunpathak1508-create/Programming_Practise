public static void main(String args[]){
    int[] arr = {0, 1, 3};
    int high=Integer.MIN_VALUE;
    int sum=0;

    for(int i=0;i<arr.length;i++){
        if(arr[i]>high){
            high=arr[i];
        }
    }

    for(int i=0;i<arr.length;i++){
        sum+=arr[i];
    }

    int expected=high*(high+1)/2;

    int missing=expected-sum;
    System.out.println(missing);
}