package BS_on_1D_array;
public class floor_and_ceil_in_sorted_array {
    public static void main(String[] args) {
        /*
         Examples:
            Input : nums =[3, 4, 4, 7, 8, 10], x= 5
            Output: 4 7
            Explanation: The floor of 5 in the array is 4, and the ceiling of 5 in the array is 7.

            Input : nums =[3, 4, 4, 7, 8, 10], x= 8
            Output: 8 8
            Explanation: The floor of 8 in the array is 8, and the ceiling of 8 in the array is also 8.
         */
        int[] nums = {3, 4, 4, 7, 8, 10};
        int target = 2;
        System.out.println(binarySearch(nums, target));
    }
    static String binarySearch (int [] nums , int target){
        int start = 0;
        int end = nums.length - 1;
        int floor = 0;
        int ceil = 0;

        while (start <= end){
            int mid =(start + end) / 2;
            if (target == nums[mid]){
                return target + " " + target;
            }
            if (target <= nums[0] ){
                return -1 +" " + ceil;
            }
            if (target >= nums.length -1){
                return floor + " " + -1;
            }

            if (target > nums[mid] ){
                start = mid + 1;
                floor = mid;
            }
            else if (target < nums[mid]){
                end = mid - 1;
                ceil = mid;
            }
        }
        return nums[floor] + " " + nums[ceil] ;
    }
}
