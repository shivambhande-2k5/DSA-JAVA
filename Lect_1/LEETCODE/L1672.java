package LEETCODE;

public class L1672 {
    public static void main (String [] args){

        /* 
         * Input: accounts = [[1,2,3],[3,2,1]]
            Output: 6
            Explanation:
            1st customer has wealth = 1 + 2 + 3 = 6
            2nd customer has wealth = 3 + 2 + 1 = 6
            Both customers are considered the richest with a wealth of 6 each, so return 6.
         */
        int [][] accounts = {{1,2,3}, {3,2,1}} ;
        System.out.println(LinearSearch(accounts));
        
    }
    static int LinearSearch (int[][] accounts){

        int max = 0 ;
        
        for (int row = 0 ; row< accounts.length ; row++){
            int add = 0 ;
            for (int col = 0 ; col < accounts[row].length ; col ++ ){
                
                add = add + accounts[row][col] ; 
                
            }
            if (add > max ){
                max = add ;
                 
            }
            }
            return max;
        }
    }
    

