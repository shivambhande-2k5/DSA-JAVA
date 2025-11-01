public class main {
    public static void main(String[] args) {
                
    }
    static int maxLinearSearch (int[][] arr) {

        for (int row = 0 ; row < arr.length ; row++){
            for (int col = 0 ; col < arr[row].length ; col++){
                int value = arr[0][0];         
                if (value < arr[row][col]){
                    value = arr[row][col];
                    return value ;

            }
        }

        }
        return 0;

    }}
    

