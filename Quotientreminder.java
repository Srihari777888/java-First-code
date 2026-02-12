import java.util.Scanner;
class Quotientreminder{
    public static void main(String[] args){
        int dividend,divisor;
        System.out.println("pls enter two numbers: ");
        Scanner cat = new Scanner(System.in);
        dividend=cat.nextInt();
        divisor=cat.nextInt();
        int quotient=dividend/divisor;
        int reminder=dividend%divisor;
        System.out.println("finall division of two numbers: ");
        System.out.println(quotient+" : is quotient of given two numbers");
        System.out.println(reminder+" : is reminder of given two numbers");
    }
}