class sample1{
    int num=10;                  //super for parent variable
}
class sample2 extends sample1{
    int num=100;                // this for global
    void set(){
        int num=123;           // this is local
        System.out.println(super.num);
        System.out.println(this.num);
        System.out.print(num);
    }
}
class q24{
    public static void main(String[] args) {
        sample2 sc=new sample2();
        sc.set();
    }
}