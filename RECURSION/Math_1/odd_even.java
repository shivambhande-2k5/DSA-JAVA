package RECURSION.Math_1;

public class odd_even{

    public static void main (String [] args){
        int n = 10 ;           // 1010
        System.out.println(isOdd(n));
    }
    private static boolean isOdd (int n){
        return (n & 1) == 1 ;           // 1 --> 0001
    }
}


