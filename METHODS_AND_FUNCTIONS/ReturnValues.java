package METHODS_AND_FUNCTIONS;

public class ReturnValues {
    //Method to find maximum of two numbers
    static int max(int a, int b){
        if(a>b){
            return a;
        }else{
            return b;
        }
    }
    public static void main(String[] args) {
        System.out.println("Maximum of the two numbers is: "+max(3,2));
    }
}
