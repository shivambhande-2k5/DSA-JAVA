package MyPractice;

import java.util.Arrays;

public class TDArrayQuestion {
    public static void main (String [] args){
        /*
         * // Ek 2D array diya gaya hai
                int[][] nums = {
                    {5, 8, 9},
                    {14, 3, 7},
                    {21, 17, 6}
                };

                // Target = 17

                // ➤ Tera task hai ek function banana:
                // 🔹 Target 2D array me search karo
                // 🔹 Agar mil jaye to [row, col] return karo
                // 🔹 Agar nahi mile to [-1, -1] return karo

                // ➤ Fir main() function me result ko Arrays.toString() se print karo

         */
        int[][] nums = {
                    {5, 8, 9},
                    {14, 3, 7},
                    {21, 17, 6}
                };
        int target = 17 ;
        int[] ans = LinearSearch(nums, target);
        System.out.print(Arrays.toString(ans));

    }
    static int[] LinearSearch (int [][] nums , int target){
        if (nums.length == 0){
            return new int[] {-1,-1};

        }
        for (int row = 0 ; row < nums.length ; row ++ ){
            for (int col = 0; col < nums[row].length ; col++ ){
                if (nums[row][col] == target){
                    return new int[] {row,col};
                }
            }
        }
        return new int[] {-1,-1};
    }
}
