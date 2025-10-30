package METHODS_AND_FUNCTIONS;

public class PassByValue {
    static void modify(int a){
        a+=5;
        System.out.println("Inside method modify, a = "+a);
    }
    public static void main(String[] args) {
        int a = 5;
        modify(a);
        System.out.println("Outside method, a = "+a);
    }
}
