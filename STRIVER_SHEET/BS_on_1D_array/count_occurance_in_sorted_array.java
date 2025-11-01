package BS_on_1D_array;
public class count_occurance_in_sorted_array {
    public static void main(String[] args) {
       /*
       Examples:
        Input: arr = [0, 0, 1, 1, 1, 2, 3], target = 1
        Output: 3
        Explanation: The number 1 appears 3 times in the array.

        Input: arr = [5, 5, 5, 5, 5, 5], target = 5
        Output: 6
        Explanation: All elements in the array are 5, so the target appears 6 times.
 */     
        int [] array = {0, 0, 1, 1, 1, 2, 3 };
        int target = 1;
        int start = firstOccurance(array, target);
        int last = lastOccurance(array, target);
        int count = last - start + 1;
        System.out.println(start);
    }
    static int firstOccurance(int[] arr, int target){

        int start = 0 ;
        int end = arr.length - 1;
        int first = -1 ;

        while (start <= end){
            int mid = (start + end)/ 2;

            if (target == arr[mid]){
                if ( mid == 0 || arr[mid - 1] != arr[mid]){
                    first = mid ;
                end = mid - 1;
            else if (target < arr[mid]){
                end = mid- 1;
            }
            else {
                start = mid + 1;
                }
            }
        }
        return first ;
    }

    static int lastOccurance(int[] arr, int target){

        int start = 0 ;
        int end = arr.length - 1;
        int last = -1 ;

        while (start <= end){
            int mid = (start + end)/ 2;

            if (target == arr[mid]){
                if ( mid == arr.length - 1 || arr[mid + 1] != arr[mid]){
                    last = mid ;
                    start = mid + 1;
                else if (target < arr[mid]){
                    end = mid- 1;
                }
                else {
                    start = mid + 1;
                }
            }

        }
        return last;
}
}
