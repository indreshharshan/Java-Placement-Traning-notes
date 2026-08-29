import java.util.Scanner;
class q9{
    static boolean Prime(int num){
        boolean flag=true;
        for(int i=2;i<num;i++){
            if(num%i==0){
                flag=false;
            }
        }return flag;

    }
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Number :");
        int num=sc.nextInt();
        System.out.print(Prime(num));
    }
}