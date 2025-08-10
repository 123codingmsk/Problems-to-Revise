/*Given an array of integers arr[] of size n,
the task is to rotate the array elements to the left by d positions.
 */
public class RotateAnArray {

    /*static void rotateAnArray(int[] arr, int d){
        int n = arr.length;
        for(int i=d; i<n; i++){
            int temp = arr[i];
            arr[i] = arr[i-d];
            arr[i-d] = temp;
        }
        for(int i=0; i<n; i++){
            System.out.printf(arr[i]+" ");
        }
    }*/
    static void rotateArr(int arr[], int d) {
        int n = arr.length;
        int[] temparr = new int[n];

        for(int i = 0; i < n; i++){
            int place = (i - d + n) % n; //formula
            temparr[place] = arr[i];
        }
        for(int i = 0; i < n; i++){
            arr[i] = temparr[i];
        }
        for(int i=0; i<n; i++){
            System.out.print(arr[i]+" ");
        }
    }

    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5};
        int shifts = 2;
        rotateArr(arr, shifts);
    }
}
