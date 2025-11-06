package ARRAYS;
import java.util.Scanner;

class Two_DArrayBasics {
    public static void main(String[] args) {

        //Declaration and definition of 2-D Arrays
        int[][] matrix = new int[2][3];  // 2 rows and 3 columns

        //Initialisation of 2-D Arrays
        int[][] numMatrix = {{2,3},{4,5}};

        // Input 2D array elements
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of rows: ");
        int r = sc.nextInt();

        System.out.println("Enter the number of columns: ");
        int c = sc.nextInt();

        int[][] newMatrix = new int[r][c];

        for(int i=0; i<r; i++){
            for(int j=0; j<c;j++){
                System.out.println("Enter the element: ");
                newMatrix[i][j] = sc.nextInt();
            }
        }
        sc.close();

        // 2D Arrays output

        System.out.println("The 2D Array: ");
        for(int i=0; i<r; i++){
            for(int j=0; j<c; j++){
                System.out.print(newMatrix[i][j]+" ");
            }
            System.out.println();
        }
    }
}
