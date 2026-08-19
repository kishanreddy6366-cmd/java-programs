package Day0;
import java.util.Scanner;

public class Calculator {
    public static void main(String[]args){
        Scanner Scanner = new Scanner(System.in);
        System.out.println("enter first number:");
        int a = Scanner.nextInt();
        System.out.println("enter second number:");
        int b = Scanner.nextInt();
        System.out.println("addition="+(a+b));
        System.out.println("subtraction="+(a-b));
        System.out.println("multiplication="+(a*b));
        if(b != 0){
            System.out.println("division="+(a/b));
        }
        Scanner.close();
    }

}
