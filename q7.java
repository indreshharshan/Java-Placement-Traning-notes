import java.util.*;

class q7 {
    public static void main(String[] agrs) {
        Scanner sc = new Scanner(System.in);
        Random r = new Random();

        int count = 3;
        boolean flag = true;
        while (flag) {
            System.out.println("Enter Password");
            int defaultpass = 123;
            int userpass = sc.nextInt();

            if (defaultpass == userpass) {

               
                int otp = 1000 + r.nextInt(9000);
                System.out.println("Your OTP is: " + otp);

                System.out.print("Enter OTP: ");
                int userOtp = sc.nextInt();

                if (otp == userOtp) {

                    System.out.println("OTP Verified Successfully");

                    boolean menu = true;

                    while (menu) {

                        System.out.println("Calculator Menu ");
                        System.out.println("1. Add");
                        System.out.println("2. Subtract");
                        System.out.println("3. Multiply");
                        System.out.println("4. Divide");
                        System.out.println("5. Exit");
                        System.out.print("Enter your choice: ");

                        int choice = sc.nextInt();

                        if (choice == 5) {
                            System.out.println("Thank You...");
                            menu = false;
                        } else {

                            System.out.println("Enter two numbers");
                            int num1 = sc.nextInt();
                            int num2 = sc.nextInt();

                            if (choice == 1) {
                                System.out.println("Answer: " + (num1 + num2));
                            } 
                            else if (choice == 2) {
                                System.out.println("Answer: " + (num1 - num2));
                            } 
                            else if (choice == 3) {
                                System.out.println("Answer: " + (num1 * num2));
                            } 
                            else if (choice == 4) {
                                if (num2 == 0) {
                                    System.out.println("Cannot divide by zero");
                                } else {
                                    System.out.println("Answer: " + (num1 / num2));
                                }
                            } 
                            else {
                                System.out.println("Invalid Choice");
                            }
                        }
                    }

                } else {
                    System.out.println("Invalid OTP");
                }

                return;

            } else {
                count--;
                System.out.println(count + " attempt(s) Left");

                if (count == 0) {
                    flag = false;
                    System.out.println("Your Account is Blocked");
                }
            }
        }
    }
}