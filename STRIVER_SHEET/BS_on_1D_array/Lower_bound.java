package BS_on_1D_array;
public class Lower_bound {
    public static void main(String[] args) {
        int[] nums = {3, 5, 8, 15, 19};
        int target = 9;
        System.out.println(lowerBound(nums, target)); // Output: 3
    }

    static int lowerBound(int[] nums, int target) {
        int start = 0;
        int end = nums.length - 1;
        int ans = nums.length; 

        while (start <= end) {
            int mid = start + (end - start) / 2;

            if (nums[mid] >= target) {
                ans = mid;     
                end = mid - 1;  
            } else {
                start = mid + 1; 
            }
        }
        return ans;
    }
}
