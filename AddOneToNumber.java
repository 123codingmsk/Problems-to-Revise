import java.util.Arrays;

public class AddOneToNumber {

//    static void addOne(int[] arr){
//        int n = arr.length;
//        String output = "";
//        int carry = 1;
//        for(int i=n-1; i>=0; i--){
//            if(arr[i] == 9 && i != 0){
//                arr[i] = 0;
//            }else{
//                arr[i] = arr[i] + carry;
//                carry = 0;
//            }
//        }
//        for(int i=0; i<n; i++){
//            System.out.print(arr[i]+" ");
//        }
//    }
    static int[] addOne(int[] arr){
        int n = arr.length;
        int carry = 1;
        for(int i=n-1; i>=0; i--){
            int sum = arr[i] + carry;
            if(sum == 10){
                arr[i] = 0;
                carry = 1;
            }else{
                arr[i] = sum;
                carry = 0;
            }
        }
        if(carry == 1){
            int[] newArr = new int[n+1];
            newArr[0] = 1;
            return newArr;
        }
        return arr;
    }

    public static void main(String[] args) {
        int[] arr = {1,2,9};
        int[] res = addOne(arr);
        for(int num : res){
            System.out.print(num + " ");
        }
    }
}
