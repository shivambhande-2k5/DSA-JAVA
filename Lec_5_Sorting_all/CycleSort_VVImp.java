package Lec_5_Sorting_all;

import java.util.Arrays;

public class CycleSort_VVImp {
    public static void main (String [] args){
        int [] array = {3,5,2,1,4};
        cycleSort(array);
        System.out.println(Arrays.toString(array));
    }
    static void cycleSort (int[] arr){

        int index = 0 ;
        while (index < arr.length){   // 0 to 4
            int correctIndex = arr[index] - 1;
            if (arr[index] != arr[correctIndex]){     // matlab 3 mera index 2 ke element (2) jaisa hai ? nahi
                                                     // index 2 pe 3 hona chahiye na to 3 hai ya nhi check krta hai !! 
                //  swap 
                int temp = arr[index];
                arr[index] = arr[correctIndex];
                arr[correctIndex] = temp ;
            }
            else {
                index++;
            }
        }   
    }
}
