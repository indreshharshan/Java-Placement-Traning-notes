import java.util.Scanner;
class q5{
    public static void main(String[]kolhi){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter ur Score");
        int Score=sc.nextInt(); 
        if(Score<=100 && Score>90){
            System.out.println("O grade");
        }
        else if (Score<=90 && Score>80)
        {
            System.out.println("A");
        }
        else if(Score<=80 && Score>60){
            System.out.println("B+");
        }
        else if(Score<=50 && Score>50){
            System.out.println("B");
        }
        else{
            System.out.println("F");
        }
    }

}