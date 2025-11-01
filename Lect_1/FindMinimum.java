

public class FindMinimum {
    public static void main(String[] args) {
        int [] array = {21,32,10,3,41,42,66};
        System.out.println(LinearSearch(array));
    }
    
    static int LinearSearch (int[] arr){

        int first = arr[0];
        
        for (int i = 1 ; i < arr.length ; i++){
            if (first > arr[i] ){
                first = arr[i];
            }
        }
        return first;
    }
}


