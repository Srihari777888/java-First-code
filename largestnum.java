import java.io.*;
import java.util.Scanner;
class largestnum{
    public static void main(String[] args){
        double num1,num2,num3;
        System.out.println("Enter values :");
        Scanner hari = new Scanner(System.in);
        num1=hari.nextDouble();
        num2=hari.nextDouble();
        num3=hari.nextDouble();
        if(num1 >= num2 && num2 >= num3){
            System.out.println(num1 + " Largest number");
        }else if(num2 >= num1 && num2 >= num3){
            System.out.println(num2 + " Largest number");
        }
        else{
            System.out.print(num3+" largest number");
        }

    }
}