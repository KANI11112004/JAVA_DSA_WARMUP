package PATTERN_PROBLEMS;
import java.util.Scanner;

class PatternEight {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of rows: ");
        int n = sc.nextInt();

        // Alphabet Pattern
        
        for(int i=1; i<=n; i++){
            int alp = 65;
            for(int j=1; j<=i; j++){
                System.out.print((char)alp +" ");
                alp++;
            }
            System.out.println();
        }
        sc.close();
    }    
}