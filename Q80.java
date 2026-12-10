import java.util.Scanner;
class lcm{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
        int prod=a*b;
        int lcm=0;
        int gcd=0;
        for(int i=1;i<=a && i<=b;i++){
            if(a%i==0 && b%i==0){
                gcd=i;
            }
        }
        lcm=prod/gcd;
        System.out.print(lcm);
    }
}