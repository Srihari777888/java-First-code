import java.util.Scanner;
class sumofnatural{
    public static void main(String[] args){
    Scanner cat= new Scanner(System.in);
    System.out.println("Enter a number: ");
    int sum=0;
    int num=cat.nextInt();
        for(int i =0;i<=num;i++){
            sum=sum+i;
    }

    System.out.println("Sum of the "+num+" natural numbers is : "+sum);
}
}
///using while condition
/// while(i<=num)
/// sum=sum+i or sum +=i;
// i++;
//System.out.println(sum);