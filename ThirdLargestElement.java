public class ThirdLargestElement {

    static int findThirdLargestElement(int[] arr){
        int n = arr.length;
        int first = Integer.MIN_VALUE, second = Integer.MIN_VALUE, third = Integer.MIN_VALUE;

        for(int i=0; i<n; i++){
            if(arr[i] > first){
                third = second;
                second = first;
                first = arr[i];
            }else if(arr[i] > second && arr[i] < first){
                third = second;
                second = arr[i];
            }else if(arr[i] > third && arr[i] < second){
                third = arr[i];
            }
        }
        return third;
    }

    //T.C --------> O(n)
    //S.C --------> O(1)

    public static void main(String[] args) {
        int[] arr = {-10, -5, 4, 6, 2, -1 };
        var res = findThirdLargestElement(arr);
        System.out.println(res);
    }
}
