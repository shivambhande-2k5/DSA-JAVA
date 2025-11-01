package RECURSION.Math_1;

public class L_FindUnique {
    public static void main (String []args){
        int[] arr = {2,3,1,4,2,1,3,6,4};
        System.out.println(Unique(arr));

    }
    static int Unique (int[] arr){
        int unique = 0;

        for (int n:arr){
            unique ^= n ;
        }
        return unique;
    }
}
