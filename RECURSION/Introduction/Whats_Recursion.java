package RECURSION.Introduction;

public class Whats_Recursion {
    public static void main (String[] args){
        // Q. Create a function that prints the first 5 numbers. 
        // Without repeating the function call and multiple lines in a functions 

        number(1);
    }

    // FUNCTION KO USSKI KE ANDAR CALL KRTE HAI 
    // USKO HI RECURSION KEHTE HAI ....
    
    static void number (int n){
        System.out.println(n);
        number( n + 1 );               // n + 1 --> 
    
   }
}
