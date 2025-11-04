package ARRAYS;

class ArrayDeclaration {
    public static void main(String[] args) {
        // Declaration: Declare an array reference variable (no memory allocated yet)

        int[] arr;

        // Definition: Allocate memory for 5 integers on the heap (array object created)

        arr = new int[5];

        // Initialization: Assign values to each element in the array

        arr[0] = 10;
        arr[1] = 20;
        arr[2] = 30;
        arr[3] = 40;
        arr[4] = 50;

        // Print the array elements to verify initialization
        
        System.out.println("Array elements:");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
