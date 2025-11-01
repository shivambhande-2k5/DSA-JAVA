package Lec_2;

public class main{
    public static void main (String [] args) {

        int [] array = {1,3,5,12,19,23,31,36,43,48,50};  // 0 + 10 / 2 = 5 
        int target = 36 ;
        System.out.println(BinarySearch(array, target));
        
    }
    static int BinarySearch (int [] arr , int target){
        int start = 0 ;
        int end = arr.length -1 ;
        
        while (start <= end){
            int mid = (start + end) / 2 ;
            
            if (target > arr[mid] ){
                start = mid +1 ;
            }
            else if (target < arr[mid]){
                end = mid - 1 ;
            }
            else {
                return mid;
            }
        }
        return -1 ;
        }
    }
