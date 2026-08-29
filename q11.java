class q11 {

    static int factor(int n, int i) {

        if (i == n) {
            return;
        }

        if (n % i == 0) {
            System.out.println(i);
        }

        factor(n, i + 1);
    }

    public static void main(String[] args) {

        int n = 10; int i=0;
        factor(n, i);

    }
}