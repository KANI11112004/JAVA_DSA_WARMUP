package ARRAYS;

class DefaultValues {
    public static void main(String[] args) {

        //Declaring and defining different types of arrays

        int[] intArr = new int[3];
        boolean[] boolArr= new boolean[3];
        double[] dblArr = new double[3];

        //Using for-each loop to output the default values in the arrays defined

        System.out.println("Default values in integer array: ");
        for(int num:intArr){
            System.out.print(num+" ");
        }System.out.println();

        System.out.println("Default values in double array: ");
        for (double d : dblArr) {
            System.out.print(d+" ");
        }System.out.println();

        System.out.println("Default values in boolean array: ");
        for(boolean b:boolArr){
            System.out.print(b+" ");
        }
    }
}
