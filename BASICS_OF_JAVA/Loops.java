public class Loops {
    public static void main(String[] args) {
        
        //for loop (printing 1 to 10)
        for(int i=1; i<=10; i++){
            System.out.println(i);
        }

        //while loop (sum of first 5 natural numbers)
        int i = 1, sum=0;
        while(i<=5){
            sum+=i;
            i++;
        }
        System.out.println("Sum of first 5 natural numbers: "+sum);

        //do-while (printing table of 7)
        int n=1;
        do{
            System.out.println("7 X "+n+" ="+ (7*n));
            n++;
        }while(n<=10);

        //nested for loop (printing triangle pattern)
        for(int k=1;k<=5;k++){
            for(int j=1;j<=k;j++){
                System.out.print("*");
            }
            System.out.println();
        }

    }
}
