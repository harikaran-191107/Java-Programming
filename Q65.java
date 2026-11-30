import java.util.Scanner;
class Multitable{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the table to be printed:");
        int table=sc.nextInt();
        System.out.print("Enter the last number:");
        int last=sc.nextInt();
        for(int i=1;i<=last;i++){
            System.out.print(i+"*"+table+"=");
            System.out.println(i*table);
        }
    }
}