abstract class sample2{
    abstract void set();    //abstratct method has no body (half completed)
    void get(int a){        // concreate method (fully completed)
        System.out.println("Hi");
    }
}
class sample extends sample2{
    void set(){          //child class inherited to completed abstract method
        System.out.println("123");
    }
    void get(int a,int b){
        System.out.println("abc");
    }
}
class q27{
    public static void main(String[] args) {
        sample2 ss=new sample();
        sample sc=new sample();
        ss.get(0);
        sc.get(0,0);
    }
}

