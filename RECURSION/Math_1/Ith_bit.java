package RECURSION.Math_1;

public class Ith_bit {
    public static void main (String[] args){

        int num = 10;
        System.out.println(find_bit(num));
    }
    static int find_bit (int num){
        if (num & (1 << (num - 1))){
            return 
        }
        return num;
    }
}
