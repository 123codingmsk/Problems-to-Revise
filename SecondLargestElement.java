public class SecondLargestElement {

    static int findSndLargestElement(int[] arr){
        int n = arr.length;
        int secondLargeEle = Integer.MIN_VALUE, firstLargeEle = Integer.MIN_VALUE;

        for(int i=0; i<n; i++){
            if(arr[i] > firstLargeEle){
                secondLargeEle = firstLargeEle;
                firstLargeEle = arr[i];
            }else if(arr[i] > secondLargeEle && arr[i] < firstLargeEle){
                secondLargeEle = arr[i];
            }
        }
        return secondLargeEle;
    }
    public static void main(String[] args){
        int[] arr = {-10, -3, -5, 6, -20};
        var res = findSndLargestElement(arr);
        System.out.println(res);
    }
}
