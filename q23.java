class sample1{
    int num=69;
}
class sample2 extends sample1{
    String name="Poda Potta Dhaya";
}
class sample3 extends sample2{
    String age="69";
}
class sample4 extends sample1{
    int score=200;
}
class q23{
    public static void main(String[] args) {
        sample4 s4=new sample4();
        sample2 s2=new sample2();
        System.out.println(s4.num);
        System.out.println(s2.name);
    }
}