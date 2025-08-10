import java.util.Arrays;

class Result{
    int[] arr;
    int occ;

    Result(int[] arr, int occ){
        this.arr = arr;
        this.occ = occ;
    }
}

public class RemoveAllOccOfElement {

    static Result findOccandReturnArr(int[] arr, int ele){
        int n = arr.length;

        int tracker = 0;
        for(int i=0; i<n; i++){
            if(arr[i] != ele){
                int temp = arr[i];
                arr[i] = arr[tracker];
                arr[tracker] = temp;
                tracker++;
            }
        }
        return new Result(arr, tracker);
    }

    public static void main(String[] args) {
        int[] arr = {0,1,3,0,2,2,4,2};
        int ele = 2;
        Result res =  findOccandReturnArr(arr, ele);
        System.out.println(Arrays.toString(res.arr));
        System.out.println(res.occ);
    }
}
