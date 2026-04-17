
public class largest_element {
    public static void main(String[] args) {
        int[] arr = utils.randomArray(10,0,100);
        int largest = arr[0];
        for(int i = 1; i<arr.length;i++){
            if (arr[i] > largest){

                largest = arr[i];
            }

        }
        utils.printArray(arr);
        System.out.println(largest);

    }
}
