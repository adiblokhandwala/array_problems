public class missing_number {
    public static void main(String[] args) {

        // you can do this using brute force: by linear search or better method is through hashing but it requires extra space
        int[] arr = {1,2,3,4,5,6,8,9,10};
        int n = arr.length + 1;
        //here we have 1 to n in arrays with 1 number missing so length of array is 1 less than n
        int sum = 0;
        for(int i =0; i<arr.length;i++){
            sum += arr[i];
        }
        int actual_sum = (n*(n+1))/2;
        int missing_number = actual_sum - sum;
        System.out.println(missing_number);

        int xor1 = 0;
        // for(int i = 1; i<=n;i++){
        //     xor1 = xor1^i;
        // }
        int xor2 = 0;
        for(int i = 0; i<arr.length; i++){
            xor2 = xor2^arr[i];
            xor1 = xor1 ^ (i+1); //here this will run from 1 to n ( bcz n = arr.length + 1)
        }
        xor1 ^= arr.length+1; 

        int missing = xor1 ^ xor2;
        System.out.println(missing);

    }
}
