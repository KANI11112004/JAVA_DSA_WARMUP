package ARRAYS;

class MinMaxElement {
    static int minElement(int[] arr){
        int min = Integer.MAX_VALUE;
        for (int value : arr) {
            if(value<min){
                min = value;
            }
        }
        return min;
    }
    
    static int maxElement(int[] arr){
        int max = Integer.MIN_VALUE;
        for (int value : arr) {
            if(value>max){
                max = value;
            }
        }
        return max;
    }

    public static void main(String[] args) {
        int[] arr = {10,56,8,76,55};
        System.out.println("The minimum element is: "+minElement(arr));
        System.out.println("The maximum element is: "+maxElement(arr));
    }
}
