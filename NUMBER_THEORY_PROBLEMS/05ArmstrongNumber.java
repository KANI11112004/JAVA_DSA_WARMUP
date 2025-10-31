package NUMBER_THEORY_PROBLEMS;
import java.util.Scanner;

class ArmstrongNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number: ");
        int num = sc.nextInt();
        int temp=num;

        int sum = 0;
        int n=0;

        while(temp!=0){
            temp/=10;
            n++;
        }
        int num2 = num;
        while(num2!=0){
            int rem = num2%10;
            sum += (int)Math.pow(rem,n);
            num2/=10;
        }
        
        if(num==sum){
            System.out.println("The number is an Armstrong number.");
        }else{
            System.out.println("The number is not an armstrong number.");
        }
        sc.close();
    }    
}
