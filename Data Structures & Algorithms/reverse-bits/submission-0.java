class Solution {
    public int reverseBits(int n) {
        int ans = 0;
        for (int i = 0; i < 32; i++){
            // get last bit
            int lastBit = n & 1;

            // remove last bit from n
            n = n >> 1;

            // add last bit to ans
            ans = ans << 1; // make space for the last bit
            ans = ans | lastBit;
        }

        return ans;
    }
}
