import java.util.Scanner;
public class Hello{
    public static void main(String[] args){
        int a1,a2;
        Scanner hari=new Scanner(System.in);
        System.out.println("Enter any two numbers: ");
        a1=hari.nextInt();
        a2=hari.nextInt();
        System.out.println(a1+a2 + " Sum of two numbers");
    }
}