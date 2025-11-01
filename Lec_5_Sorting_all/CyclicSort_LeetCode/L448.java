package Lec_5_Sorting_all.CyclicSort_LeetCode;

import java.util.ArrayList;
import java.util.List;

public class L448 {
    public static void main (String [] args){

        int [ ] nums = {4,3,2,7,8,2,3,1};
        List<Integer> missing = findDisappearedNumbers(nums); // store result
        System.out.println(missing);

    }
    public static List<Integer> findDisappearedNumbers(int[] nums) {
        
        int index = 0 ;
        while (index < nums.length){
            int correct_index = nums[index] - 1;

            if (nums[index] > 0 && nums[index] != nums[correct_index]){

                //SWAP 
                int temp = nums[index];
                nums[index] = nums[correct_index];
                nums[correct_index] = temp ;

            }
            else {
                index ++ ;
            }
        }
        List<Integer> ans = new ArrayList<>();

        for (int i = 0 ; i < nums.length ; i++){
            if (nums[i] != i + 1){
                ans.add(i + 1);
            }
        }
        return ans ;
    }
}

