import java.util.Scanner;
class NumberEquality{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the number1:");
        int a=sc.nextInt();
        System.out.print("Enter the number2:");
        int b=sc.nextInt();
        System.out.print("Enter the number3:");
        int c=sc.nextInt();
        if(a==b && b==c ){
            System.out.print("the given numbers are equal");
        }
        else{
            System.out.print("the given numbers are not equal");
        }
    }
}