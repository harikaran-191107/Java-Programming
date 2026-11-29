import java.util.Scanner;
class Calculator{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.print("enter the digit1:");
        int a=sc.nextInt();
        System.out.print("enter the digit2:");
        int b=sc.nextInt();
        System.out.print("enter the choice:");
        int choice=sc.nextInt();
        switch(choice){
            case 1:{
                System.out.print("Addition: "+(a+b));
                break;
            }
            case 2:{
                System.out.print("Subtraction: "+(a-b));
                break;
            }  
            case 3:{
                System.out.print("Multiplication: "+(a*b));
                break;
            }      
            case 4:{
                System.out.print("Division: "+(a%b));
                break;
            }       
        }
    }
}