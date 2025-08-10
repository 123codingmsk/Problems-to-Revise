/*
* Given an array arr[] of size n and an integer k, the task is to insert a duplicate of k adjacent to its every occurrence. Keep array's original length same by removing the elements from the back.

Examples:

Input: arr[] = [1, 0, 2, 3, 0, 4, 5, 0], K = 0
Output: [1, 0, 0, 2, 3, 0, 0, 4]
Explanation: The given array [1, 0, 2, 3, 0, 4, 5, 0] is modified to [1, 0, 0, 2, 3, 0, 0, 4] after insertion of two 0's and truncation of two extra elements.

Input: arr[] = [7, 5, 8], K = 8
Output: [7, 5, 8]
Explanation: After inserting an adjacent 8 into the array, it got truncated to restore the original size of the array.   */

public class InsertAdjacentDuplicate {

    static void insertele(int[] arr, int k){
        int n = arr.length;

        int include = 0;
        int zeroCount = 0;
        for(int num : arr){
            if(num == k){
                include = include + 2;
                zeroCount++;
            }else{
                include++;
            }
            if(include >= n){
                break;
            }
        }

        int i = n - 1;
        int j = n - 1 - zeroCount;

        while(j >= 0){
            arr[i] = arr[j];
            if(arr[j] == k && i-1 >= 0){
                arr[i-1] = k;
                i -= 2;
            }else{
                i--;
            }
            j--;
        }

        for(int val : arr){
            System.out.print(val+" ");
        }

    }

    public static void main(String[] args) {
        int[] arr = {1,0,2,3,0,4,5,0};
        int k = 0;
        insertele(arr, k);
    }
}
