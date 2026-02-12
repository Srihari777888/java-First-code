import java.io.*;
import java.util.Scanner;
class multiply{
    public static void main(String[] args){
        float f1;
        float f2;
        System.out.println("Enter float values");
        Scanner cat = new Scanner(System.in);
        f1=cat.nextFloat();
        f2=cat.nextFloat();
        float p = f1 * f2;
        System.out.println("Multiply of two numbers is: "+p);
    }
}