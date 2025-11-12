package STRING;
import java.util.Scanner;

class StringBasics {
    public static void main(String[] args) {
        
        //String Declaration and initialisation
        String str1 = "Hello";
        String str2 = new String("World");

        //Taking input from user
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your name: ");
        String name = sc.nextLine();

        //String Concatenation
        String greeting = str1+" "+name+"!";
        System.out.println(greeting);

        //String length and access
        System.out.println("Length: "+name.length());

        System.out.println("The first character: "+name.charAt(0));

        //Comapring Strings: str1, str2
        System.out.println(str1 +" is equal to "+str2+": "+str1.equals(str2));

        sc.close();

    }
}
