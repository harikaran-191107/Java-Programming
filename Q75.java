import java.util.Scanner;
class Armstrong{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int num=sc.nextInt();
        int temp=num;
        int n;
        int count=0;
        int val;
        int sum=0;
        while(num>0){
            n=num%10;
            count++;
            num=num/10;
        }
        num=temp;
        while(num>0){
            n=num%10;
            val=(int)Math.pow(n,count);
            sum+=val;
            num=num/10;
        }
        System.out.println(sum);
        if(sum==temp){
            System.out.print("Armstrong");
        }
        else{
            System.out.print("Not armstrong");
        }
    }
}