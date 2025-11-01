public class L744 {
    public static void main (String [] args){
        /*
         * Example 1:
            Input: letters = ["c","f","j"], target = "a"
            Output: "c"
            Explanation: The smallest character that is lexicographically greater than 'a' in letters is 'c'.
         */

        char[] letters = {'c','f','j'};
        char target = 'a';
        System.out.println(binarySearch(letters, target));
        }
        static char binarySearch (char[] letters, char target){

            int start = 0;
            int end = letters.length - 1;
             
            while (start <= end){
                int mid =(start + end) / 2 ;
                
                if (target < letters[mid] ){
                    end = mid - 1;
                }
                if (target > letters[mid]){
                    start = mid + 1;
                }  
            }
            return letters[start % letters.length];
        }

    }


