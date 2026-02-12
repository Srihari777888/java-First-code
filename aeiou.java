import java.util.Scanner;
class aeiou{
    public static void main(String[] args){
        System.out.println("enter a letter:");
        Scanner cat = new Scanner(System.in);
        char ch=cat.next().charAt(0);
        switch(ch){
            case 'a':
            case 'e':
            case 'i':
            case 'o':
            case 'u':
            System.out.println(ch + " is vowel");
            break;
            default:
            System.out.println(ch + " is consonant");
        }
        
    }
}