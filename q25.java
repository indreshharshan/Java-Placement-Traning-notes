class sample1{
    void set(){
        System.out.println("123");
    }
}
class sample2 extends sample1{
    void set(){
        System.out.println("Pokieee");
    }
}
class q25{
    public static void main(String[] args) {
        sample2 s2=new sample2();
        s2.set();
    }
}