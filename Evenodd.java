import java.util.Scanner;
class Evenodd{
    public static void main(String[] args){
        Scanner jani=new Scanner(System.in);
        System.out.println("Enter a number: ");
        int num=jani.nextInt();
        if (num % 2 ==0){
              System.out.println(num + " : is Even number");
        }else{
              System.out.println(num + ": is odd number: ");
        }
        jani.close();

    }
}