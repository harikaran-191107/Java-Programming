import java.util.Scanner;
class Prod{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.print("enter the digit:");
        int num=sc.nextInt();
        int prod=1;
        for(int i=1;i<=num;i++){
            num=num%10;
            prod*=i;
        }
        System.out.print("the product of the digits are:"+prod);
    }
}