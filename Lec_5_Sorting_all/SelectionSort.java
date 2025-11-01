
// INCOMPLETE

public class SelectionSort {
    public static void main (String[] args){
        int [] arr = { 2,3,45,65,46 };
        int large = largeIndex(arr);
        System.out.println(swap(arr, large));

    }
    static int largeIndex (int[] arr){
        int large = 0;

        for (int i = 1; i <= arr.length - 1; i ++){
            if (arr[large] < arr[i]){
                 large = i;
            }
        }
        return large     ;
    }
    static void swap (int[] arr, int large){
        large = largeIndex(arr);
        int last = arr.length - 1;

        for (int i = 0; i < arr.length - 1 - i ; i++){
            int temp = large ;
            large = last;
            last = temp;

        }
        
    }
}
