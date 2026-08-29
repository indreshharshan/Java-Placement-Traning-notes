class q12 {

    static int printnum(int i, int j) {
        if (j == i - 1) {
            return i;
        }

        System.out.println(j);
        return printnum(i, j - 1);
    }

    public static void main(String[] args) {
        int i = 400, j = 500;
        System.out.println(printnum(i, j));
    }
}