public class L33_google {
    public static void main (String [] args){

        int [] nums ={4,5,6,7,0,1,2};
        int target = 8;
        int ans = findTarget(nums, target);
        System.out.println(ans);


    }
    static int findPivot (int[] arr){

        int start = 0 ;
        int end = arr.length - 1;

        while (start <= end ){
            int mid = (start + end)/ 2 ;

            if (mid < end && arr[mid] > arr[mid + 1]){
                return mid ;

            }
            if (mid > start && arr[mid] < arr[mid - 1]){
                return mid - 1 ;
            }
            if (arr[start]< arr[mid]){
                end = mid - 1;

            }else {
                start = mid + 1;
            }
        }
        return -1;

    }
    static int findTarget (int[] arr ,int target){
        
         int pivot = findPivot(arr);

        if (pivot == -1) {
            // Array not rotated
            return binarySearch(arr, target, 0, arr.length - 1);
        }

        if (arr[pivot] == target) {
            return pivot;
        }

        if (target >= arr[0]) {
            return binarySearch(arr, target, 0, pivot - 1);
        } else {
            return binarySearch(arr, target, pivot + 1, arr.length - 1);
        }
    }
    static int binarySearch (int[] arr ,int target ,int start, int end){

        while (start <= end ){
            int mid = (start + end)/2 ;
            if (target == arr[mid]){
                return mid;
            }
            if (target < arr[mid] ){
                end = mid - 1;
            }
            else {
                start = mid + 1;
        }
    }
    return -1;
}
}

   