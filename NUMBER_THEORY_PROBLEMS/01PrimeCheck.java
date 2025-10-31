package NUMBER_THEORY_PROBLEMS;
import java.util.Scanner;

class PrimeCheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number to check for prime: ");
        int n = sc.nextInt();
        
        int count = 0;
        int root = (int)Math.sqrt(n);
        for (int i=2; i<=root; i++){
            if(n%i==0){
                count++;
                break;
            }
        }
        if(count==0){
            System.out.println("The number is prime.");
        }else{
            System.out.println("The number is not prime.");
        }
        sc.close();
    }
}
