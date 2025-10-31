package PATTERN_PROBLEMS;
import java.util.Scanner;

class PatternNine {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of rows: ");
        int n = sc.nextInt();

        // Butterfly Pattern

        int sp = n-2;  
        int st = 1;        
        for(int i=1; i<=n; i++){
            for(int j=1; j<=st;j++){
                System.out.print("*");
            }
            for(int k=1; k<=sp; k++){
                System.out.print(" ");
            }

            if(i==(n/2)+1){
                st--;
                for(int l=1; l<=st; l++){
                    System.out.print("*");
                }
                st++;
            }else{
                for(int l=1; l<=st; l++){
                    System.out.print("*");
                }
            }

            if(i<(n/2)+1){
                sp-=2;
                st++;
            }else{
                sp+=2;
                st--;
            }
            System.out.println();
        }        
        sc.close();
    }    
}
