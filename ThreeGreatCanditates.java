//find the triplet where the product is maximum

public class ThreeGreatCanditates {

    static int maxProduct(int[] arr){
        int n = arr.length;

        // we are tracking minimums cause think like,
        // 2 minimums * 1 maximum = largest element
        // 3 maximums products is also largest element
        int max1 = Integer.MIN_VALUE, max2 = Integer.MIN_VALUE, max3 = Integer.MIN_VALUE;
        int min1 = Integer.MAX_VALUE, min2 = Integer.MAX_VALUE;

        for(int i=0; i<n; i++){
            if(arr[i] > max1){
                max3 = max2;
                max2 = max1;
                max1 = arr[i];
            }else if(arr[i] > max2 && arr[i] < max1){
                max3 = max2;
                max2 = arr[i];
            }else if(arr[i] > max3 && arr[i] < max2){
                max3 = arr[i];
            }

            //tracking minimums
            if(arr[i] < min1){
                min2 = min1;
                min1 = arr[i];
            }else if(arr[i] < min2){
                min2 = arr[i];
            }
        }
        System.out.println(max1+" * "+max2+" * "+max3+"= "+(max1 * max2 * max3));
        System.out.println(min1+" * "+min2+" * "+max1+"= "+(min1 * min2 * max1));
        return Math.max(max1 * max2 * max3, min1 * min2 * max1);
    }

    public static void main(String[] args) {
        int[] arr = {-10, -3, 5, 6, -20};
        System.out.println("the largest triplet product = "+maxProduct(arr));
    }
}

//T.C==========>O(n)
//S.C --------->O(1)
