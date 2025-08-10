public class StockBuySell {

    static int findMaxProfit(int[] arr){
        int maxProf = 0;
        int n = arr.length;
        int minBuy = arr[0];

        for(int i=1; i<n; i++){
            maxProf = Math.max(maxProf, arr[i] - minBuy);
            minBuy = Math.min(minBuy, arr[i]);
        }
        return maxProf;
    }

    public static void main(String[] args) {
        int[] arr = {1,3,6,9,11};
        System.out.println(findMaxProfit(arr));
    }
}
