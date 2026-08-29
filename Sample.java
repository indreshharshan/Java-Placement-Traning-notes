class Sample{
    static int x;
    public static void main(String[]mji){
    Sample s1=new Sample();
    s1.x=10;
    Sample s2=new Sample();
    s2.x=25;
    x=30;
    System.out.print("x="+s1.x);
    System.out.print(" x="+s2.x);
    }
}