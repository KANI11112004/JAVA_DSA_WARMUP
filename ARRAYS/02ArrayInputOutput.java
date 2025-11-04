package ARRAYS;
import java.util.Scanner;

class ArrayInputOutput {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of elements: ");
        int n = sc.nextInt();

        // Array Declaration and definition
        int[] arr = new int[n];

        // Input array elements
        for(int i=0; i<n; i++){
            System.out.println("Enter element: ");
            arr[i] = sc.nextInt();
        }

        // Output array elements 
        System.out.println("The array elements are: ");
        for(int num:arr){
            System.out.print(num+" ");
        }

        sc.close();

    }    
}
