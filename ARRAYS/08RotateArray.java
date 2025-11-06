package ARRAYS;

import java.util.Scanner;

class RotateArray {
    static void leftRotate(int[] arr, int k) {
        int n = arr.length;
        k = k % n;
        for (int i = 0; i < k; i++) {
            int temp = arr[0];
            for (int j = 0; j < n - 1; j++) {
                arr[j] = arr[j + 1];
            }
            arr[n - 1] = temp;
        }

        for (int num : arr) {
            System.out.print(num + " ");
        }

    }

    static void rightRotate(int[] arr, int k) {
        int n = arr.length;
        k = k % n;
        for (int i = 0; i < k; i++) {
            int temp = arr[n - 1];
            for (int j = n - 1; j > 0; j--) {
                arr[j] = arr[j - 1];
            }
            arr[0] = temp;
        }
        for(int num: arr){
            System.out.print(num+" ");
        }

    }

    public static void main(String[] args) {
        int[] arr = { 23, 10, 20, 56, 89, 75 };

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of rotations: ");
        int k = sc.nextInt();

        System.out.println("Enter the direction left (l) or right (r): ");
        char ch = sc.next().charAt(0);

        if (ch == 'l') {
            leftRotate(arr, k);
        } else if (ch == 'r') {
            rightRotate(arr, k);
        } else {
            System.out.println("Invalid input");
        }

        sc.close();

    }
}
