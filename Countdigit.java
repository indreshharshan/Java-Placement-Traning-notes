class Countdigit{
    public static void main(String[]args){
        int n=1234, c=0; 
        while(n!=0){
            c++; // c=c+1 
            n=n/10;
            
        } 
        System.out.print(c);
    } 
    
}