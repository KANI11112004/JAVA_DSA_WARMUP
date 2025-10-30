package PATTERN_PROBLEMS;
import java.util.Scanner;

class PatternThree {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of rows: ");
        int n = sc.nextInt();
        
        // Diamond Pattern

        int st = 1;
        int sp = n/2;

        for(int i=1; i<=n; i++){
            for(int j=1; j<=sp; j++){
                System.out.print(" ");
            }
            for(int k=1; k<=st; k++){
                System.out.print("*");
            }
            if(i<((n/2)+1)){
                sp--;
                st+=2;
            }else{
                sp++;
                st-=2;
            }
            System.out.println();
        }
        sc.close();
    }
}
