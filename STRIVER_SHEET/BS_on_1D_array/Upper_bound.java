package BS_on_1D_array;


public class Upper_bound {
    public static void main(String[] args) {
        int[] nums = {3, 5, 8, 15, 19};
        int target = 15;
        System.out.println(upperBound(nums, target));

    }
    static int upperBound (int[] nums, int target){
        int start = 0 ;
        int end = nums.length - 1;

        while (start <= end){
            int mid = (start + end)/ 2;
            if (target == nums[mid]){
                return mid;
            }
            if (nums[mid] < target){
                start = mid + 1;
            }
            else {
                end = mid - 1;

            }
        }
        return start;

    }   
}
