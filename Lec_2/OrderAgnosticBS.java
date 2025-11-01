package Lec_2;

public class OrderAgnosticBS {
    public static void main (String [] args){

        int[] array = {210,200,100,95,40,15,5,-10,-49,-100};
        int target = 5 ;
        System.out.println(OrderAgnosticBS(array, target));


    }
    static int OrderAgnosticBS (int [] arr , int target){

        int start = 0;
        int end = arr.length - 1 ;
        boolean isAsc = arr[start] < arr[end] ; 
        
        while (start <= end){
            
            int mid = (start + end) / 2 ;
            if (arr[mid] == target){

                return mid ;
            }
            
            if (isAsc) {
                if (target > arr[mid]){
                    start = mid + 1 ;
                    }
                    else {
                        end = mid - 1 ;
                    }
                }
                else {
                    if (target < arr [mid]){
                        start = mid + 1 ;
                    }
                    else {
                        end = mid - 1;
                    }
                }
        }
            return -1 ;

        }}
    

