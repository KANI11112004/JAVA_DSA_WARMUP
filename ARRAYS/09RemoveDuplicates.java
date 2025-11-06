//Removing duplicate elements from a sorted array.

package ARRAYS;

class RemoveDuplicates {
    static void removeDupl(int[] arr){
        int n = arr.length;
        if(n==0){return;}

        int[] newArr = new int[n];
        int j=0;
        newArr[j++] = arr[0];

        for(int i=1; i<n; i++){
            if(arr[i]!=arr[i-1]){
                newArr[j++] = arr[i];
            }
        }
        
        for(int k=0; k<j; k++){
            System.out.print(newArr[k]+" ");
        }
    }
    public static void main(String[] args) {
        int[] arr = {10,10,20,30,40,40,45,50,50,60,65,75,75};
        removeDupl(arr);
    }
}
