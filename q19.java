class q19 {
    public static void main(String[] args) {
        Sample ss = new Sample();
        ss.get();
    }
}

class Sample {
    int pass = 2112;

    void get() {
        int pass = 789;
        this.pass = 133422;

        System.out.println(this.pass);
        System.out.println(pass);
    }
}