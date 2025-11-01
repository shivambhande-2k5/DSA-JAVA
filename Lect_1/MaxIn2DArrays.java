public class MaxIn2DArrays{
    public static void main (String [] args){
         int [][] array = {
                            {23,4,1},
                            {18, 192, 3, 9},
                            {21,4,53,78 }} ;
        int ans = LinearSearch(array);
        System.out.println(ans);
    }
    static int LinearSearch (int[][] arr){
        if (arr.length==0){
            return -1;

        }

        for (int row = 0 ; row < arr.length ; row++){
            for (int col = 0 ; col < arr[row].length ; col ++){
                int value = arr [0][0] ;
                if (arr[row][col] > value){
                    value = arr [row][col];
                    return value ;
                }
            }
        }
        return -1;
    }   


}