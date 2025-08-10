import java.util.ArrayList;
import java.util.Collections;

/*Given an array arr[] of size n, the task is to find all the Leaders in the array.
An element is a Leader if it is greater than or equal to all the elements to its right side.

Note: The rightmost element is always a leader. */
public class ArrayLeaders {

    static ArrayList<Integer> findLeaders(int[] arr){
        ArrayList<Integer> res = new ArrayList<>();
        int n = arr.length;

        int maxRight = arr[n-1];
        res.add(maxRight);

        for(int i=n-2; i>=0; i--){
            if(arr[i] >= maxRight){
                maxRight = arr[i];
                res.add(maxRight);
            }
        }
        Collections.reverse(res);
        return res;
    }

    public static void main(String[] args) {
        int[] arr = {16, 17, 4, 3, 5, 2};
        ArrayList<Integer> res =  findLeaders(arr);

        for(int n : res){
            System.out.print(n+" ");
        }
    }
}
