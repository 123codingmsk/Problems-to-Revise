/*
* Given an array arr[] containing only non-negative integers,
* your task is to find a continuous subarray (a contiguous sequence of elements)
* whose sum equals a specified value target. You need to return the 1-based indices of the
* leftmost and rightmost elements of this subarray.
* You need to find the first subarray whose sum is equal to the target.

Note: If no such array is possible then, return [-1].*/

import java.util.ArrayList;

public class IndexesOfSubarraySum {

    static ArrayList<Integer> subarraySum(int[] arr, int target) {
        // code here

        ArrayList<Integer> indexes = new ArrayList<>();
        int n = arr.length;

        /*for(int i=0; i<=n-1; i++){
            int start = i;
            int sum = 0;
            for(int j=i; j<n; j++){
                sum = sum + arr[j];
                if(sum == target){
                    int end = j;
                    indexes.add(start+1);
                    indexes.add(end+1);
                    return indexes;
                }
            }
        }
        indexes.clear();
        indexes.add(-1);
        return indexes;------------>mine T.C------>O(n^2)*/

        int start = 0, sum = 0;
        for(int end = 0; end < n; end++){
            sum = sum + arr[end];

            while(sum > target && start <= end){
                sum = sum - arr[start];
                start++;
            }

            if(sum == target){
                indexes.add(start + 1);
                indexes.add(end + 1);
                return indexes;
            }
        }
        indexes.add(-1);
        return indexes; //--------->T.C = > O(n)
    }

    public static void main(String[] args) {
        int[] arr = {1,2,3,7,5};
        int target = 12;

        ArrayList<Integer> res = subarraySum(arr, target);
        System.out.println(res);
    }
}
