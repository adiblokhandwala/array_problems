public class left_rotate_array_by_one_place {
    public static void main(String[] args) {

        int[] arr = utils.randomArray(10);
        utils.printArray(arr);
        int first = arr[0];
        for(int i = 1; i<arr.length;i++){
            arr[i-1] = arr[i];
        }
        arr[arr.length-1] = first;
        utils.printArray(arr);

    }
}
