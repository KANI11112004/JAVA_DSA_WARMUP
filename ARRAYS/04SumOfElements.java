package ARRAYS;

class SumOfElements {

    //Function to calculate sum of elements
    static int sum(int[] num){
        int sum = 0;
        for(int n:num){
            sum+=n;
        }
        return sum;
    }
    
    public static void main(String[] args) {
        int[] num = {10,20,23,46,96};
        System.out.println("The sum of the array elements is: "+sum(num));
    }
}
