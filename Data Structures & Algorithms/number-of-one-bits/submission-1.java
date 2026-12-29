class Solution {
    public int hammingWeight(int n) {
        int count = 0;
        for(int bit = 0; bit < 32; bit++){
            int mask = 1 << bit;
            if((mask & n) != 0){
                count++;
            }
        }

        return count;
    }
}
