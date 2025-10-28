public class TypeCasting {
    public static void main(String[] args) {

        //implicit casting (widening)
        int num = 10;
        double dnum = num;
        System.out.println("Int to double: "+dnum);

        //Explicit Casting (Narrowing)
        double val = 3.14;
        int ival = (int)val;
        System.out.println("Double to int: "+ival);

        //char to int conversion and vice-versa
        char ch = 'K';
        int chval = (int)ch;
        System.out.println("The ASCII value of 'K' is: "+chval);

        int asciiVal = 66;
        char character = (char)asciiVal;
        System.out.println("Character for ASCII 66 is: "+character);

        //Integer to String and vice-versa
        int n = 123;
        String str = Integer.toString(n);
        System.out.println("Integer to String: "+str);

        String s = "235";
        int strVal = Integer.parseInt(s);
        System.out.println("String to Integer: "+strVal);


    }
}
