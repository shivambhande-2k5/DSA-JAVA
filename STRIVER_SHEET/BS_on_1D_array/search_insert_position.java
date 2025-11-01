package BS_on_1D_array;
public class search_insert_position {
    public static void main(String[] args) {
        /*Examples:
        Input: nums = [1, 3, 5, 6], target = 5
        Output: 2
        Explanation: The target value 5 is found at index 2 in the sorted array. Hence, the function returns 2.

        Input: nums = [1, 3, 5, 6], target = 2
        Output: 1
        Explanation: The target value 2 is not found in the array. However, 
        it should be inserted at index 1 to maintain the sorted order of the array. */
        int [] nums ={1, 3, 5, 6};
        int target = 4;
        System.out.println(binarySearch(nums, target));
    }
    static int binarySearch (int[] nums ,int target){
        int start = 0;
        int end = nums.length - 1;

        while (start <= end){
            int mid = (start + end)/ 2;
            if (target < nums[mid]){
                end = mid - 1;
            }else {
                start = mid + 1;
            }
        }
        return start;
    }
}
