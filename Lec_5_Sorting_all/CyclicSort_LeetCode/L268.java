package Lec_5_Sorting_all.CyclicSort_LeetCode;

public class L268 {
    void main (String [] args){
        int [ ] arr = {9,6,4,2,3,5,7,0,1};
        int missing = cycleSort(arr);
        System.out.println(missing);


    }
    public int cycleSort (int[] arr){
        int index = 0 ;

        while (index < arr.length ){
            int correctIndex = arr[index] ;
            if (arr[index] < arr.length && arr[index] != arr[correctIndex] ){
                
                int temp = arr[index];
                arr[index] = arr[correctIndex];
                arr[correctIndex] = temp ;

            }
            else {
                index ++ ;
            }
        }

        for (int j = 0 ; j < arr.length ; j++){
            if (arr[j] != j){
                return j ;
            }
        }
        return arr.length ;
    }
}
