public static void main(String args[]) {
    int[] arr={1,2,3,3,1};
    int index=arr.length;

    for(int i=0;i<arr.length;i++){
        int ele=arr[i];
        for(int j=i+1;j<arr.length;j++){
            if(ele==arr[j]){
                if(i<index){
                    index=i;
                }  
                break;
            }
        }        
    }

    
    if(index<arr.length){
        System.out.println(arr[index]);
    }
    else{
        System.out.println("NO REPEATING ELEMENTS");
    }
   
   
}
