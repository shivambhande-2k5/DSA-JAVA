package Lec_5_Sorting_all.CyclicSort_LeetCode;

public class L287 {
    public static void main (String [ ] args ){
        int [] nums = {3,1,3,4,2};
        System.out.println(findDuplicate(nums));
    }
    static int findDuplicate(int[] nums) {
          
        int index = 0 ;

        while (index < nums.length){
            int correct_index = nums[index] - 1 ;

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
        int ans = 0;
        for (int i = 0 ; i< nums.length ; i++){
            if (nums[i] == nums[nums[i] - 1]){
                ans = nums[i];
            }
        }
       return ans ;
    }
}
