package NUMBER_THEORY_PROBLEMS;
import java.util.Scanner;

class GcdAndLcm {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter two integers: ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int m = a, n=b;
        while(a%b!=0){
            int rem = a%b;
            a=b;
            b=rem;
        }
        System.out.println("The required GCD is: "+b);

        int lcm = (m*n)/b;
        System.out.println("The required lcm is: "+lcm);
        sc.close();
    }    
}
