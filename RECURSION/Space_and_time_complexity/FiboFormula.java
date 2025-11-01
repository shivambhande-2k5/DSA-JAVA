package RECURSION.Space_and_time_complexity;

public class FiboFormula {
    public static void main (String[] args){
        
        // for (int i = 0; i < 11; i++) {
        //    System.out.println(formula(i)); 
        // }
        System.out.println(formula(3));
    }
    static int formula(int n){
        return (int) (Math.pow(((1+ Math.sqrt(5)) / 2) , n) / Math.sqrt(5));
    }
    
}
