import java.util.Scanner;
class NumberCount{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the number:");
        int num=sc.nextInt();
        int count=0;
        for(int i=0;i<num;i++){
            num=num%10;
            count++;
        }
        if(count==2){
            System.out.print("the number is in 2 digit");
        }
        else if(count==3){
            System.out.print("the number is in 3 digit");
        }
        else{
            System.out.print("the number is in 4 digit");
        }
    }
}