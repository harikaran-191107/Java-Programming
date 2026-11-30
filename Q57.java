import java.util.Scanner;
class ElectricityBill{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.print("enter the units:");
        int unit=sc.nextInt();
        System.out.print("enter the amount per unit:");
        float cost=sc.nextFloat();
        float Totalamt;
        float ogcost;
        if(unit<=200){
            System.out.print("the electricity bill is zero");
        }
        else{
            ogcost=unit-200;
            System.out.println("the number of units consumed extra:"+ogcost);
            Totalamt=cost*ogcost;
            System.out.print("the totalamount to be paid is:"+Totalamt);
        }
    }
}