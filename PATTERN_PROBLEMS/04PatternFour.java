package PATTERN_PROBLEMS;

import java.util.Scanner;

class PatternFour {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of rows: ");
        int n = sc.nextInt();

        // Hollow Diamond Pattern

        int osp = n / 2;
        int insp = -1;
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= osp; j++) {
                System.out.print(" ");
            }
            System.out.print("*");
            if (insp > 0) {
                for (int k = 1; k <= insp; k++) {
                    System.out.print(" ");
                }
                System.out.print("*");
            }

            if (i < (n / 2) + 1) {
                osp--;
                insp += 2;
            } else {
                osp++;
                insp -= 2;
            }
            System.out.println();
        }
        sc.close();
    }
}
