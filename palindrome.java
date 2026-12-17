public static void main(String args[]){
    String word="Madam";
    
    int len=word.length();

    String reversed="";

    for(int i=len-1;i>=0;i--){
        
        reversed+=word.charAt(i);
    }

    if(word.toLowerCase().equals(reversed.toLowerCase())){
        System.out.println("Word is Palindrome");

    }
    else{
        System.out.println("Word is not a Palindrome");
    }
}

