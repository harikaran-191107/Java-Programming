import java.util.Scanner;
class Sum{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the last number to be added:");
        int num=sc.nextInt();
        int sum=0;
        for(int i=0;i<=num;i++){
            sum+=i;
        }
        System.out.print("Sum="+sum);
    }
}