package ARRAYS;

class SearchElement {
    static int linearSearch(int[] arr, int target){
        int n = arr.length;
        for(int i=0; i<n; i++){
            if(arr[i]==target){
                return i;
            }
        }
        return -1;
    }
    
    public static void main(String[] args) {
        int[] arr = {45,23,10,46,89};
        int target = 89;
        int result = linearSearch(arr, target);
        if(result!=-1){
            System.out.println("The element is found at index: "+result);
        }else{
            System.out.println("Element not found.");
        }
    }
     
}
