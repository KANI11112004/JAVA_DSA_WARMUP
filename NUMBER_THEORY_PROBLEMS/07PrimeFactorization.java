package NUMBER_THEORY_PROBLEMS;

import java.util.Scanner;

class PrimeFactorization {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number: ");
        int n = sc.nextInt();
        int num = n;

        while(num%2==0){
            System.out.println(2+" ");
            num/=2;
        }

        for(int i=3; i<=(int)Math.sqrt(num);i+=2){
            while(num%i==0){
                System.out.println(i+" ");
                num/=i;
            }
        }

        if(num>2){
            System.out.println(num);
        }
        sc.close();
    }
}