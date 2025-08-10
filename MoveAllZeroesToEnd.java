/*Given an array of integers arr[],
the task is to move all the zeros to the end of the array while
maintaining the relative order of all non-zero elements.*/

public class MoveAllZeroesToEnd {

    static void swap(int[] arr, int a, int b){
        int temp = arr[a];
        arr[a] = arr[b];
        arr[b] = temp;
    }

    static int[] moveallzeroesToEnd(int[] arr){
        int tracker = 0;
        for(int i=0; i<arr.length; i++){
            if(arr[i] != 0){
                swap(arr, i, tracker);
                tracker++;
            }
        }
        return arr;
    }

    public static void main(String[] args) {
        int[] arr = {1,2,0,4,3,0,5,0};
        int[] res = moveallzeroesToEnd(arr);
        for(int i=0; i<res.length; i++){
            System.out.print(res[i]+", ");
        }
    }
}
