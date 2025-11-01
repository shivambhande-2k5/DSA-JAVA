package BS_on_1D_array;
public class peak_in_array {
    public static void main(String[] args) {
        /*
         * Examples:
            Input : arr = [1, 2, 3, 4, 5, 6, 7, 8, 5, 1]
            Output: 7
            Explanation: In this example, there is only 1 peak that is at index 7.

            Input : arr = [1, 2, 1, 3, 5, 6, 4]
            Output: 1
            Explanation: In this example, there are 2 peak numbers at indices 1 and 5. We can consider any of them.
         */
        int [] array = {1, 2, 1, 3, 5, 6, 4};
        System.out.println(binarySearch(array));

    }
    static int binarySearch (int [] array ){
        int start = 0;
        int end = array.length -1;

        while (start < end){
            int mid = (start +end) / 2;

            if (array[mid+1] > array[mid]){
                start = mid + 1;
            }
            else {
                end = mid;

            }
        }
        return end;
    }
}
