import java.util.ArrayList;

public class RearrangeArrPosNeg {

    static void rearrangeArr(int[] arr){
        int n = arr.length;

        ArrayList<Integer> pos = new ArrayList<>();
        ArrayList<Integer> neg = new ArrayList<>();

        for(int i=0; i<n; i++){
            if(arr[i] >= 0){
                pos.add(arr[i]);
            }else{
                neg.add(arr[i]);
            }
        }

        int posIndx = 0, negIndx = 0;
        int i = 0;
        while(posIndx < pos.size() && negIndx < neg.size()){
            if(i % 2 == 0){
                arr[i] = pos.get(posIndx++);
                i++;
            }else{
                arr[i] = neg.get(negIndx++);
                i++;
            }
        }

        while(posIndx < pos.size()){
            arr[i] = pos.get(posIndx++);
            i++;
        }
        while (negIndx < neg.size()){
            arr[i] = neg.get(negIndx++);
            i++;
        }

        for(int num : arr){
            System.out.print(num +" ");
        }
    }

    public static void main(String[] args) {
        int[] arr = {1,2,3,-4,-1,4};
        rearrangeArr(arr);
    }
}
