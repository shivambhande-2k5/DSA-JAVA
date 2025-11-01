public class L1095 {
    public static void main (String [] args){

        /*  Input: mountainArr = [1,2,3,4,5,3,1], target = 3
            Output: 2
            Explanation: 3 exists in the array, at index=2 and index=5.
            Return the minimum index, which is 2. */
        int[] mountainArr ={0,1,2,4,2,1};
        int target = 3 ;
        System.out.println(OrderAgnosticBS(mountainArr, target));
    } 
    static int OrderAgnosticBS (int[] mountainArr, int target){

        int start = 0 ;
        int end  = mountainArr.length - 1;
        boolean isAsc = mountainArr[start] <= mountainArr[end];

        while (start <= end ){
            int mid = (start + end)/ 2;
            if (isAsc){
                if (target < mountainArr[mid]){
                    end = mid - 1 ;
                }
                else if (target > mountainArr[mid]){
                    start = mid + 1;

                }
                else {
                    return mid;
                }
            }
            else {
                if (target < mountainArr[mid]){
                    start = mid + 1;
                }
                else if (target > mountainArr[mid]){
                   end = mid - 1 ;

                }
                else {
                    return mid;
                }
            }
        }
        return -1;
    }
}
    // static int binarySearch (int [] mountainArr , int target){

    //     int start = 0;
    //     int end = mountainArr.length - 1 ;

    //     while ( start <= end){
    //         int mid = (start + end ) / 2 ;
    //         if (target == mountainArr[mid]){
    //             return mid ;
    //         }
    //         if (target < mountainArr[mid]){
    //             start = mid + 1 ;

    //         }
    //         else { 
    //             end = mid - 1 ;
    //         }

    //     }
    //     return -1 ;
//     }
// }
