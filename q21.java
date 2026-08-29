class q21{
    public static void main(String[] args) {
        demo c1=new demo(100);
        demo c2=new demo(120);
        System.out.println(c1.data);
        System.out.println(c2.data);
    }
}
class demo{
    int data;
    demo(int data){
        this.data=data;
    }
}