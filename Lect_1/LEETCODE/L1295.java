package LEETCODE;

public class L1295 {
    public static void main (String [] args){

        /*
         * Example 1:

                Input: nums = [12,345,2,6,7896]
                Output: 2
                Explanation: 
                12 contains 2 digits (even number of digits). 
                345 contains 3 digits (odd number of digits). 
                2 contains 1 digit (odd number of digits). 
                6 contains 1 digit (odd number of digits). 
                7896 contains 4 digits (even number of digits). 
                Therefore only 12 and 7896 contain an even number of digits.

        
                        */
        int[] nums = {12,345,2,6,7896,4444};
        System.out.println(LinearSearch(nums));

    }
    static int LinearSearch (int[] arr ){
        if (arr.length == 0){
            return -1 ;
        }
        
        int ans = 0 ;
        for (int i = 0 ; i < arr.length ; i++){
                String str = Integer.toString(arr[i]);
                int length = str.length(); 
                if (length % 2 == 0){
                    ans = ans + 1;
                }
            }
            return ans;
            
        }
    }
        
    
