class demo {
static boolean isPalindrome(int x) {
        int c=0,rem=0,temp=x;
        while(x!=0){
            rem=x%10;
            c=c*10+rem;
            x=x/10;
        }return c==temp;
    }
    public static void main(String[]args){
        int x=121;
        System.out.print(isPalindrome(x)?"palindrome":"Not palindrome");
    }

};