public class Linear_search_algo{

static int linearsearch (int[] arr , int target ){

    if (arr.length == 0){
        return -1 ;
    }
    
    for (int index =0 ; index < arr.length ; index ++){
        if (arr[index] == target){
            return index ;
        }
    }
    return -1 ;

    // 2ND APPROACH : 

    // if (arr.length == 0 ){
    //     return -1 ;
    // }

    // for (int element : arr){
    //     if (element == target)
    //     return element ; 
    // }
    // return -1 ;


    // 3RD APPROACH : 

    // for (int element : arr){
    //     if (element == target)
    //     return element ; 
    // }

    // return Integer.MAX_VALUE ;

}
    public static void main(String[] args) {

        int[] arr = {21,3,32,4,45,542};
        int target = 45 ;
        int ans = linearsearch (arr,target);
        System.out.println(ans);
    
    }
}