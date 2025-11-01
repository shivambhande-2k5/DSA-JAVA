public class first_and_last_occurance {
    public static void main (String[] args){
        int [] nums = { 5,7,7,8,8,10 };
        int target = 8;

        System.out.println(firstOccurance(nums, target));
        System.out.println(lastOccurance(nums, target));
    }
    static int firstOccurance (int [] nums, int target){
        int start = 0 ;
        int end = nums.length - 1 ;
        int first = -1;

        while (start <= end){
            int mid = (start + end) / 2 ;

            if (nums[mid] == target){
                if (mid == 0 || nums[mid - 1] != nums[ mid ]){
                    first = mid ;

                }
                end = mid - 1;
            }
            if (target > nums[mid]){
                start = mid + 1;
            }
            else {
                end = mid - 1;
            }
        }
        return first ;
    }

static int lastOccurance (int [] nums, int target){
              
    int start = 0 ;
    int end = nums.length - 1 ;
    int last = -1;

    while (start <= end) {
        int mid = (start + end)/ 2;

        if (mid < nums.length -1 || nums[mid + 1] != nums[mid]){
            last = mid;
        }
        start = mid + 1 ;

        if (target > nums[mid]){
            start = mid + 1;
        }
        else {
            end =mid - 1;
        }
    }
    return last ;

}}
