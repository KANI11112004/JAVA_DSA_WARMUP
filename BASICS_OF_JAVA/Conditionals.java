import java.util.Scanner;

public class Conditionals {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your age to check eligibility: ");
        int age = sc.nextInt();

        if(age<=0 || age>150){
            System.out.println("Invalid age");
        }
        else if(age>=18){
            System.out.println("You are eligible to vote.");
        }
        else{
            System.out.println("You are not not eligible to vote.");
        }

        sc.close();
    }
}
