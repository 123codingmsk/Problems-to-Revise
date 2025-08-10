/*
 Given a binary array arr[] consisting of only 0s and 1s,
 find the length of the longest contiguous sequence of either 1s or 0s in the array.*/

public class MaximumConsecutiveOnes {

    static int findLongestSequence0or1(int[] arr){
        int n = arr.length;
        int count = 1;

        for(int i=1; i<n; i++){
            if(arr[i] == arr[i-1]){
                count++;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        int[] arr = {0,1,0,1,1,1,1};
        System.out.println(findLongestSequence0or1(arr));
    }
}
