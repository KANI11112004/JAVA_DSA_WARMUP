import java.util.Scanner;

public class Functions {
    static int sum(int a, int b){
        int sum = a+b;
        return sum;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter two integers: ");
        int a = sc.nextInt();
        int b = sc.nextInt();

        System.out.println("Reqiured Sum: " + sum(a,b));
        sc.close();
    }
}