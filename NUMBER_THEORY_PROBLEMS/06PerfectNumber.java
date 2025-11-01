package NUMBER_THEORY_PROBLEMS;
import java.util.Scanner;

class PerfectNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number: ");
        int num = sc.nextInt();     

        int sum=0;
        int root = (int)Math.sqrt(num);
        for(int i=1;i<=root;i++){
            if(num%i==0){
                sum+=i;
                if(i!=(num/i) && (num/i)!=num){
                    sum+=(num/i);
                }
            }
        }
        if(sum==num){
            System.out.println("The number is a perfect number.");
        }else{
            System.out.println("The number is not a perfect number.");
        }

        sc.close();
    }
}
