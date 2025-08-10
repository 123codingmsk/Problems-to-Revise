public class KadanesAlgorithm {

    static int maxSubarraySum(int[] arr) {
        // Code here
        int sum = 0;
        int n = arr.length;
        int maxi = arr[0];

        for(int i=0; i<n; i++){
            sum = sum + arr[i];
            maxi = Math.max(maxi, sum);
            if(sum < 0){
                sum = 0;
            }
        }
        return maxi;
    }

    public static void main(String[] args) {
        int[] arr = {2,3,-8,7,-1,2,3};
        int n = arr.length;

        System.out.println(maxSubarraySum(arr));
    }
}
