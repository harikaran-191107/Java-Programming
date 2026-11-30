import java.util.Scanner;
class Even{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the last number:");
        int num=sc.nextInt();
        System.out.println("the number list is:");
        for(int i=1;i<=num;i++){
            if(i%2==0){
                System.out.print(" "+i);
            }
        }
    }
}