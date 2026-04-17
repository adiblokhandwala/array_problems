public class left_rotate_arrary_by_k_places {
    public static void main(String[] args) {
        int[] arr = utils.randomArray(10);
        utils.printArray(arr);
        // brute(arr, 11);
        // optimal(arr, 3);
        optimal_right_rotate(arr, 3);
        
        utils.printArray(arr);
        

    }

    public static void brute(int[] arr, int k){

        if(k>arr.length) k = k%arr.length;

        int[] temp = new int[k];
        //copying first k elements
        for(int i=0; i<k;i++){
            temp[i] = arr[i];
        }

        //shifting remaining elements
        for(int i = k;i<arr.length;i++){
            arr[i-k] = arr[i];
        }

        //placing the k elements at last
        for(int i = arr.length-k,j=0; i<arr.length;i++,j++){
            arr[i] = temp[j];
        }


        
    }

    public static void optimal(int[] arr, int k){
        if(k>arr.length) k = k%arr.length;
        utils.reverseArray(arr, 0, k-1);
        utils.reverseArray(arr, k, arr.length-1);
        utils.reverseArray(arr, 0, arr.length-1);
    }

    public static void optimal_right_rotate(int[] arr, int k){
        if(k>arr.length) k = k%arr.length;
        utils.reverseArray(arr, 0, arr.length-1);
        utils.reverseArray(arr, 0, k-1);
        utils.reverseArray(arr, k, arr.length-1);
    }
}
