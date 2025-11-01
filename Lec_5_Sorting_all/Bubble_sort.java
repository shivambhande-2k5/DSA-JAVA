package Lec_5_Sorting_all;

import java.util.Arrays;

public class Bubble_sort {
    public static void main (String [ ] args ){
        int [] arr = {3,1,5,4,2};
        bubbleSort(arr);
        System.out.println(Arrays.toString(arr));
    }
    static void bubbleSort (int [] arr){

        // int i --> counter 
        for (int i = 0 ; i < arr.length ; i++){
            for (int j = 1; j < arr.length - i; j++){
                if (arr[j -1] > arr[j]){
                    // swap
                    int temp = arr[j];
                    arr[j] = arr[j-1];
                    arr[j-1] = temp;
                }
            }

        }
        

    }
    
}
