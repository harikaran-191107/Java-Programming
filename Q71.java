import java.util.Scanner;
class Sumn{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.print("enter the digit:");
        int num=sc.nextInt();
        int sum=0;
        for(int i=0;i<=num;i++){
            num=num%10;
            sum+=i;
        }
        System.out.print("the sum of the digits is:"+sum);
    }
}