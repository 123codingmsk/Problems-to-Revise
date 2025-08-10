public class GetSingleDigitNumber {

    static int findSingleDigitSumOfNum(int num){
        int sum = 0;
        while(num > 0){
            int rem = num % 10;
            sum = sum + rem;
            num = num / 10;
        }
        int newSum = 0;
        if(sum > 9){
            while(sum > 0){
                int rem = sum % 10;
                newSum = newSum + rem;
                sum = sum / 10;
            }
        }
        return newSum;
    }


//    static int singleDigit(int n) {
//        int sum = 0;
//
//        // Repetitively calculate sum until
//        // it becomes single digit
//        while (n > 0 || sum > 9) {
//
//            // If n becomes 0, reset it to sum
//            // and start a new iteration.
//            if (n == 0) {
//                n = sum;
//                sum = 0;
//            }
//
//            sum += n % 10;
//            n /= 10;
//        }
//        return sum;
//    }

    public static void main(String[] args) {
        int num = 5674;
        System.out.println(findSingleDigitSumOfNum(num));
    }
}
