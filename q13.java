class q13 {

    static boolean inner(int i, int j) {

        if (i == 1) {
            return false;
        }
        if (j == i) {
            return true;
        }
        if (i % j == 0) {
            return false;
        }
        return inner(i, j + 1);
    }

    static void outer(int n1, int n2) {

        if (n1 == n2) {
            return;
        }
        if (inner(n1, 2)) {
            System.out.println(n1);
        }
        outer(n1 + 1, n2);
    }
    public static void main(String[] args) {
        outer(10, 20);
    }
}