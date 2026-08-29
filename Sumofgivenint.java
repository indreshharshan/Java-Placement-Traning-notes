class Sumofgivenint{
    public static void main(String[] args) {
    int n=7654, c=0,rem=0;
      while(n!=0){
        rem=n%10;
        c=c+rem;
        n=n/10;
      }
      System.out.println(c);
    }
}