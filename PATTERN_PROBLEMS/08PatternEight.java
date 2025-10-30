package PATTERN_PROBLEMS;
import java.util.Scanner;

class PatternEight {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of rows: ");
        int n = sc.nextInt();
        
        // Pascal's Triangle Pattern

        int counter = 1;

        for(int i=1; i<=n; i++){
            for(int j=1 ;j<=(n-i);j++){
                System.out.print(" ");
            }
            for(int k=1; k<=i; k++){
                System.out.print(counter+" ");
                
            }
            System.out.println();
        }
        sc.close();
    }    
}
