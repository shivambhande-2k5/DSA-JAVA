public class Amazon_Q {
    public static void main(String[] args) {
        int [] array = {3,5,7,9,10,90,100,130,140,160,170};
        int target =10 ;
        System.out.println(ans(array, target));
        
    }
    static int ans (int [] array , int target){

        int start = 0 ;
        int end = 1  ;

        while ( target > array[end]){
            int newstart = end  + 1 ;
            end = end + (end - start + 1)*2;
            start = newstart ;
        }
    return binarySearch(array, target,start ,end);

    }
    // find the position of the element in sorted array of infinite numbers 
    // it means that we are not able to use .length because we dont know the actual length of the array !

    static int binarySearch (int [] array , int target,int start, int end){


        while (start <= end){
            int mid = (start + end )/ 2 ;
            if (target == array[mid]){
                return mid;
            }

            if (target < array[mid]){
                end = mid - 1 ;

            }else {
                start = mid + 1 ;
            }
        }
        return -1 ;
    }
}
