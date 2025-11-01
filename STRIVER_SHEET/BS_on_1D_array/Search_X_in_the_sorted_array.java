package BS_on_1D_array;
public class Search_X_in_the_sorted_array{
    public static void main (String [] args){
        /*
          Examples:
            Input: nums = [-1,0,3,5,9,12], target = 9
            Output: 4
            Explanation: The target integer 9 exists in nums and its index is 4

            Input: nums = [-1,0,3,5,9,12], target = 2
            Output: -1
            Explanation: The target integer 2 does not exist in nums so return -1
         */
        int [] nums= {-1,0,3,5,9,12};
        int target = 0;
        int ans = binarySearch(nums, target);
        System.out.println(ans);

    }
    static int binarySearch (int[] nums, int target){

        int start = 0;
        int end =nums.length -1 ;

        while (start <= end) {
            int mid = (start + end)/ 2;

            if (target == nums[mid]){
                return mid;
            }
            if (target < nums[mid]){
                end = mid - 1;
            }
            else {
                start = mid + 1;
            }
        }
        return -1;
    }
}
