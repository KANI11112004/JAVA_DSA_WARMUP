public class Operators {
    public static void main(String[] args) {
        int a = 10, b=5;

        //Arithmetic Operators
        System.out.println("a+b: "+ (a+b));
        System.out.println("a-b: "+ (a-b));
        System.out.println("a*b: "+ (a*b));
        System.out.println("a/b: "+ (a/b));
        System.out.println("a%b: "+ (a%b));

        //Relational operators
        System.out.println("a>b: "+ (a>b));
        System.out.println("a<b: "+ (a<b));
        System.out.println("a==b: "+ (a==b));
        System.out.println("a!=b: "+ (a!=b));
        System.out.println("a>=b: "+ (a>=b));
        System.out.println("a<=b: "+ (a<=b));

        //Logical operators
        boolean p = true, q = false;

        System.out.println("p && q: "+ (p && q));
        System.out.println("p || q: "+ (p || q));
        System.out.println("!p: "+ (!p));

        //Increment and Decrement Operators
        int num = 5;

        System.out.println("num++: "+ (num++));
        System.out.println("num--: "+ (num--));
        System.out.println("++num: "+ (++num));
        System.out.println("--num: "+ (--num));

    }
    
}
