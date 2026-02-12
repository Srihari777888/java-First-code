import java.util.Scanner;
class positivenegatie{
    public static void main(String[] args){
        Scanner cat = new Scanner(System.in);
        System.out.println("Enter a number: ");
        double num = cat.nextDouble();
        if(num > 0){
            System.out.println("Given number is Positive: "+ num);
        }else if(num < 0){
            System.out.println("Given number is negatie: "+ num);
        }else{
            System.out.println("Given number is Zero: "+ num);
        }
        cat.close();
    } 
}