public class GFG_rotationCount {
    public static void main(String[] args) {
        int [] arr = {15,18,2,3,6,12};
        System.out.println(rotationCount(arr));
    }
    static int findPivot (int[] arr){
        int start = 0 ;
        int end = arr.length - 1 ;

        while (start <= end ){
            int mid = (start + end) / 2 ;
            if (mid < end && arr[mid]> arr[mid +1]){
                return mid;
            }

            if (mid > start && arr[mid] < arr[mid- 1]){
                return mid -1 ;
            }

            if (arr[start] < arr[mid]){
                end = mid - 1;

            }else {
                start = mid + 1;
            }
        }
        return -1;
    }
    static int rotationCount (int [] arr){

        int pivot = findPivot(arr);
        return pivot +1;
    }
}
