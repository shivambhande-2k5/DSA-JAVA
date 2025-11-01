import java.util.Arrays;

public class SearchIn2DArray {
    public static void main (String args []){

        // Aim: To find the target from the 2D Array
        int [][] array = {
                            {23,4,1},
                            {18, 12, 3, 9},
                            {21,4,53,78 }} ;
        int target = 9 ;
        int[] ans = LinearSearch(array, target);
        System.out.println(Arrays.toString(ans));

    }
    static int [] LinearSearch (int [][] arr , int target){
        if (arr.length == 0){
            return new int []{-1,-1};

        }

        for (int row = 0 ; row < arr.length ; row++){
            for (int col = 0 ; col < arr[row].length ; col ++){
                if (target == arr[row][col]){

                    return new int[]{row,col};
                }
            }
        }
        return new int[] {-1,-1};
    }
}
