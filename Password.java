import java.util.Scanner;

public class Password {
        Scanner sc=new Scanner(System.in);
   boolean checkpass(){
       System.out.println("ENter the password:");
       String pass=sc.next();

    if(pass.length()!=8){
       System.out.println("Password must be exactly 8 characters.");
        return checkpass();
    }
        boolean lower = false;
        boolean upper = false;
        boolean digit = false;
        boolean special = false;

        for (int i = 0; i < pass.length(); i++) {

            char ch = pass.charAt(i);

            if (ch >= 'a' && ch <= 'z') {
                lower = true;
            } else if (ch >= 'A' && ch <= 'Z') {
                upper = true;
            } else if (ch >= '0' && ch <= '9') {
                digit = true;
            } else {
                special = true;
            }
        }

        if (lower && upper && digit && special) {
            System.out.println("Password Saved sucessfully");
            return true;
        }
        if(!lower){
            System.out.println("LowerCase Missing");
        }
         if(!upper){
            System.out.println("UpperCase Missing");
        }
         if(!digit){
            System.out.println("Digit Missing");
        }
         if(!special){
            System.out.println("Special Missing");
        }

         System.out.println("Invalid password! Try again.");
         return checkpass();
       
    }
      public static void main(String[] args) {

        Password obj = new Password();
        obj.checkpass();
    }
    }