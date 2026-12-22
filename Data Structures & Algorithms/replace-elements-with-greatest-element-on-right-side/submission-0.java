class Solution {
    public int[] replaceElements(int[] arr) {
        int prefixSum[] = new int[arr.length];
        prefixSum[arr.length - 1] = -1;
        for(int i = arr.length - 2; i>= 0; i--){
            prefixSum[i] = Math.max(prefixSum[i+1],arr[i+1]);
        }

        return prefixSum;
    }
}