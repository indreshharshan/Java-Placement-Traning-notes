class intPalindrome{
     public static void main(String[] args) {
         int n=121,c=0,rem=0,temp=n;
         while(n!=0){
            rem=n%10;
            c=c*10+rem;
            n=n/10;
         }
         if(c==temp){
            System.out.println("Palindrome");
         }
         else{
            System.out.println("Not a Palindrome");
         }
     }
}