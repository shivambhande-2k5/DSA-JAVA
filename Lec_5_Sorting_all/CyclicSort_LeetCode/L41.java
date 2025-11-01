package Lec_5_Sorting_all.CyclicSort_LeetCode;

public class L41 {
    public static void main(String[] args) {
        int [] nums = {7,8,9,11,12};
        System.out.println(firstMissingPositive(nums));
    }
    public static int firstMissingPositive(int[] nums) {
        
        int index = 0 ;
        while (index < nums.length){
            int correct = nums[index] - 1;

            if (nums[index] > 0 && nums[index] <= nums.length && nums[index] != nums[correct]) {

                // SWAP 
                int temp = nums[index];
                nums[index] = nums[correct];
                nums[correct] = temp ;

            }
            else {
                index ++ ;

            }
        }
        for (int  i = 0 ; i < nums.length ; i++){
            if (nums[i] != i + 1 ){
                return i + 1 ;
            }
        }
        return nums.length + 1 ;
    }
}