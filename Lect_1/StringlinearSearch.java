public class StringlinearSearch {

    static boolean String (String str , char c){

        for (int i = 0 ; i < str.length() ; i++){
            if (c == str.charAt(i)){

                return true;
            }
        }

        return false; 
    }
    public static void main (String [] args){

        String name = "Shivam";
        char target = 'S';
        System.out.println(String(name,target));

    }
}
