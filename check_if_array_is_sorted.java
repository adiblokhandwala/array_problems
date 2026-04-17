import java.util.Arrays;

public class check_if_array_is_sorted {
    public static void main(String[] args) {
        int[] arr = utils.randomArray(10);
        Arrays.sort(arr);
        boolean sorted = true;
        for(int i = 1;i<arr.length;i++){
            if(arr[i-1]>arr[i]){
                sorted = false;
            }
        }
        System.out.println(sorted);
        
    }
}
