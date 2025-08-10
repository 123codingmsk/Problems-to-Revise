/*
Given an array arr[] and an integer k,
find the array after reversing every subarray of consecutive k elements in place.
If the last subarray has fewer than k elements,
reverse it as it is. Modify the array in place, do not return anything.*/

public class ReverseArrayInGrps {

    static void reverseArray(int[] arr, int k){
        for(int i=0; i<arr.length; i = i+k){
            int start = i, end = i+k-1;
            //index can be out of bounds, so we put a condition
            if(end >= arr.length){
                end = arr.length-1;
            }
            while(start < end){
                int temp = arr[start];
                arr[start] = arr[end];
                arr[end] = temp;
                start++;
                end--;
            }
        }
    }

    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,6,7,8};
        int k = 3;
        ReverseArrayInGrps.reverseArray(arr, k);
        for(int i=0; i<arr.length; i++){
            System.out.print(arr[i]+", ");
        }
    }
}

//T.C--------->O(N)
//S.C--------->O(1)
