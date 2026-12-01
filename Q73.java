import java.util.Scanner;
class Rev{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.print("enter the digit:");
        int num=sc.nextInt();
    
        int rem=0;
        while(num>0){
            int t=num%10;
            rem=rem*10+t;
            num=num/10;
        }
        System.out.print("the reverse of the given number is:"+rem);
    }
}