

class sample1{
    int num=10;
}
class sample2 extends sample1{
    String name="Kumar";
}
class sample3 extends sample2{
    String mark="900";
}
class sample4 extends sample3{
    int age=22;
}
class q22{
    public static void main(String[] args) {
        sample4 s4=new sample4();
        System.out.println(s4.mark);
        System.err.println(s4.age);
        System.err.println(s4.name);

    }
}