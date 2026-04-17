import java.util.*;
public class union {
    public static void main(String[] args) {
        int[] arr1 = {1,1,2,3,4,5,6,6,7,8,8,9};
        int[] arr2 = {2,3,4,4,5,6};
        ArrayList<Integer> union = new ArrayList<>();

        int last = 0;
        int i =0;
        int j =0;


        while(i<arr1.length && j<arr2.length){
            //add the smaller one
            if(arr1[i]<=arr2[j]){
                //only if its not equal to last pushbacked element
                if(arr1[i]!=last){
                    union.add(arr1[i]);
                    last = arr1[i];
                }
                i++;
            }
            else{
                if(arr2[j]!=last){

                union.add(arr2[j]);
                last = arr2[j];   
                }
                j++;
            }
        }

        //fill remaining elements of arr1 if any
        while(i<arr1.length){
            if(arr1[i]!=last){
                union.add(arr1[i]);
                last = arr1[i];
            }
            i++;
        }
        
        //fill remaining elements of arr2 if any
        
        while(j<arr2.length){
            if(arr2[j]!=last){
                union.add(arr2[j]);
                last = arr2[j];
            }
            j++;
        }

        System.out.println(union);
    }
}
