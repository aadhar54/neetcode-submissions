class Solution {
    public int arrangeCoins(int n) {
        // the sum of first K rows is (k * (k+1))/2
        // the sum can be at max be N
        // we want to find the max K such that the max sum
        // of all rows is less than equal to N
        int leftK = 1;
        int rightK = n;
        int ans = 0;

        while(leftK <= rightK){
            int midK = leftK + (rightK-leftK)/2;
            long coinsForK = (long)midK * (midK+1L)/2;

            if(coinsForK > n){
                rightK = midK - 1;
            }else if(coinsForK < n){
                ans = Math.max(ans, midK);
                leftK = midK + 1;
            }else{
                ans = midK;
                break;
            }
        }

        return ans;
    }
}