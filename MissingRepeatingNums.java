/*Given an unsorted array arr[] of size n, containing elements from the range 1 to n,
it is known that one number in this range is missing, and another number occurs twice in the array,
find both the duplicate number and the missing number. */

import java.util.ArrayList;

public class MissingRepeatingNums {

    static ArrayList<Integer> findMissingRepeating(int[] arr){
        int n = arr.length;

        int[] freq = new int[n+1];
        int missing = -1;
        int repeating = -1;

        for(int i=0; i<n; i++){
            freq[arr[i]]++;
        }

        for(int i=1; i<=n; i++){
            if(freq[i] == 0) missing = i;
            else if(freq[i] == 2) repeating = i;
        }

        ArrayList<Integer> res = new ArrayList<>();
        res.add(repeating);
        res.add(missing);

        return res;
    }

    public static void main(String[] args) {
        int[] arr = {4,3,6,2,1,1};
        ArrayList<Integer> res = findMissingRepeating(arr);

        for(int i : res){
            System.out.print(i+" ");
        }
    }
}

//T.C ----> O(N) <-----S.C

