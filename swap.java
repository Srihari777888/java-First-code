import java.util.Scanner;
public class swap {
    public static void main(String[] args){
        int m,n;
        System.out.println("Enter you m and n values: ");
        Scanner cat = new Scanner(System.in);
        m=cat.nextInt();
        n=cat.nextInt();
        System.out.println("Before swaping m is: "+m+" and n is: "+ n);
        int temp = m;
        m= n;
        n=temp;
        System.out.println("After swaping m is: "+m+" and n is: "+ n);
        System.out.println("Now enter a Fibanocci Number: ");
        int num=cat.nextInt();
        int firstterm=0,secondterm=1;
        for(int i=0;i<=num;++i){
            int nextterm=firstterm+secondterm;
            firstterm=secondterm;
            secondterm=nextterm;
            System.out.print(firstterm + ",");
        }
    }
    
}