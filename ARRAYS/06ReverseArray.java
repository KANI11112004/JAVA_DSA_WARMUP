package ARRAYS;

class ReverseArray {
    static void reverse(int[] arr){
        int n = arr.length;
        int[] rev = new int[n];
        int j=n-1;
        for(int i=0; i<n; i++){
            rev[i] = arr[j];
            j--;
        }

        System.out.println("The reverse array is: ");
        for (int num : rev) {
            System.out.print(num+" ");
        }
    }

    public static void main(String[] args) {
        int[] arr = {10,20,56,96,23,45};
        System.out.println("The original array is: ");
        for (int l : arr) {
            System.out.print(l+" ");
        }
        System.out.println();
        reverse(arr);
    }
}
