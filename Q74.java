import java.util.Scanner;
class Palindrome{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.print("enter the digit:");
        int num=sc.nextInt();
        int temp=num;
        int rem=0;
        while(num>0){
            int t=num%10;
            rem=rem*10+t;
            num=num/10;
        }
        System.out.println("the reverse of the given number is:"+rem);
        if(rem==temp){
            System.out.print("it is a palindrome");
        }
        else{
            System.out.print("it is not a palindrome");
        }
    }
}