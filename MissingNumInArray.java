/*You are given an array arr[] of size n - 1 that contains distinct integers in the range from 1 to n (inclusive).
This array represents a permutation of the integers from 1 to n with one element missing.
Your task is to identify and return the missing element. */

public class MissingNumInArray {

    static int missingNum(int arr[]) {
        // code here
        int n = arr.length+1;
        long sum = 0;

        for(int i=0; i<n-1; i++){
            sum = sum + arr[i];
        }
        long sumOfNums = (long) n *(n+1) / 2;

        return (int)(sumOfNums - sum);
    }

    public static void main(String[] args) {
        int[] arr = {1};
        System.out.println(missingNum(arr));
    }
}
