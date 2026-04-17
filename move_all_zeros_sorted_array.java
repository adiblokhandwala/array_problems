public class move_all_zeros_sorted_array {
    public static void main(String[] args) {
        int[] arr = {1,1,2,2,2,2,3,3,3,4};
        int i = 0;
        for(int  j = 1;j<arr.length;){
            if(arr[i]==arr[j] ) j++;

            else{
                utils.swap(arr,i+1,j);
                // arr[i+1] = arr[j];
                i++;
                j++;
            }
        }

        utils.printArray(arr);
        System.out.println(i+1);
        
    }
}
