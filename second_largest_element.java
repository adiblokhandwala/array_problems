public class second_largest_element {
    public static void main(String[] args) {
        int[] arr = utils.randomArray(10);
        int largest = Integer.MIN_VALUE;
        int second_largest = Integer.MIN_VALUE;
        for(int i = 0; i<arr.length;i++){
            if(arr[i]>largest){
                second_largest = largest;
                largest = arr[i];
            }
            else if(arr[i]<largest && arr[i]>second_largest){
                second_largest = arr[i];
                
            }
        }
        utils.printArray(arr);
        System.out.println(second_largest);
    }
}
