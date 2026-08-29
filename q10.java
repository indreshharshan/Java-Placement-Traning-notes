class q10{
    static void set(int i){
     if(i==10){
        return;
    }
    System.out.println("Virat");
    set(i+1);
    }
    

 public static void main(String[]args){
    int i=0;
    set(i);
}
}