public class move_zeroes_to_end {
    public static void main(String[] args) {
        int[] arr = {1,0,2,3,2,0,0,4,5,1,0,0};

        utils.printArray(arr);
        
        int j = 0; //position where next non-zero should come

        for(int i =0; i<arr.length;i++){
            if(arr[i]!=0){
                utils.swap(arr, i, j);
                j++;
            }  
        }

        utils.printArray(arr);

    }
}
