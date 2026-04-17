
import java.util.Random;
public class utils {
    public static void printArray( int[] arr){
        for(int num: arr){
            System.out.print(num + "->");
        }
        System.out.println();
    }

    public static int[] randomArray(int size, int origin  , int bound){
        return new Random().ints(size,origin,bound).toArray();
    }
    public static int[] randomArray(int size){
        return new Random().ints(size,0,100).toArray();
    }

    public static void swap(int[] arr, int i,int j){
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    public static void reverseArray(int[] arr, int start, int end){
        while(start<end){
            swap(arr, start, end);
            start++;
            end--;

        }
    }
}
