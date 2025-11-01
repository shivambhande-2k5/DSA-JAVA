package Lec_5_Sorting_all.CyclicSort_LeetCode;

import java.util.Arrays;

public class L645 {
    public static void main (String[] args){
        int [ ] nums = {1,2,2,4};
        // findErrorNums(nums);
        System.out.println(Arrays.toString(findErrorNums(nums)));
    }
    static int[] findErrorNums(int[] nums) {
        
         int index = 0 ;

        while (index < nums.length ){
            int correctIndex = nums[index]-1 ;
            if (nums[index] != nums[correctIndex] ){
                
                int temp = nums[index];
                nums[index] = nums[correctIndex];
                nums[correctIndex] = temp ;

            }
            else {
                index ++ ;
            }
        }
    
        for (int i = 0 ; i < nums.length ; i++){
            if (nums[i] != i+ 1){
                return new int[] {nums[i],i+ 1};
            }
        }
        return new int[] {-1,-1};
    }
}
