public class SearchInRange { 
    public static void main(String[] args) {

        // Searching target in the range of index (1,4)

        int [] array = {21,32,1,3,41,42,66};
        int target = 42 ;
        int start = 1; 
        int end = 5 ;
        System.out.println(LinerSearch(array, target, start, end));
        
    }

    static int LinerSearch (int[] arr, int target ,int start , int end ){
        if (arr.length == 0){
            return -1 ;

        }
        for (int i = start ; i<= end ; i++ ){
            if (target == arr[i]){
                return i;
            }
        }
        return -1 ;
    }
}