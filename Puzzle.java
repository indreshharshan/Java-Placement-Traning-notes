import java.io.FileReader;

class Puzzle {
    public static void main(String[] args) {

        try (FileReader file = new FileReader("C:\\Users\\HP\\OneDrive\\Desktop\\Java Placement Trainig\\GCD.java")) {

            int ch;

            while ((ch = file.read()) != -1) {
                System.out.print((char) ch);
            }

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}