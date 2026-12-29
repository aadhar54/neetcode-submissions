class Solution {
    public int arraySign(int[] nums) {
        java.math.BigInteger product = java.math.BigInteger.ONE;
        for (int num : nums) {
            product = product.multiply(java.math.BigInteger.valueOf(num));
        }

        int comparison = product.compareTo(java.math.BigInteger.ZERO);
        if (comparison > 0) {
            return 1;
        } else if (comparison < 0) {
            return -1;
        } else {
            return 0;
        }
    }
}