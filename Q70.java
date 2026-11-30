import java.util.Scanner;
class Count{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the digit:");
        int num=sc.nextInt();
        int count=0;
        for(int i=0;i<num;i++){
            num=num%10;
            count++;
        }
        System.out.print("the number of digit given is:"+count);
    }
}