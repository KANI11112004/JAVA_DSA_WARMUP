package METHODS_AND_FUNCTIONS;
import java.util.Scanner;

public class SimpleRecursion {

    //Recursive method to find factorial of a number.

    static int factorial(int n){
        if(n<=1){
            return 1;
        }
        return n* factorial(n-1);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter an integer: ");
        int n = sc.nextInt();

        System.out.println("The required factorial is: "+ factorial(n));
        sc.close();
    }
}
