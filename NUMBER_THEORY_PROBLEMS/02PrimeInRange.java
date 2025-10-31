package NUMBER_THEORY_PROBLEMS;
import java.util.Scanner;

class PrimeInRange {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the start and end of range: ");
        int start = sc.nextInt();
        int end = sc.nextInt();

        for(int i=start; i<=end; i++){
            int count = 0;
            int root = (int)Math.sqrt(i);
            for(int j=2; j<=root; j++){
                if(i%j==0){
                    count++;
                    break;
                }
            }
            if(count==0){
                System.out.println(i+" is prime.");
            }
        }

        sc.close();
    }
}
