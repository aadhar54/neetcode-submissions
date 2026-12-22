class Solution {
    public int[] findErrorNums(int[] nums) {
        int n = nums.length;
        int dup = -1;
        int lost = -1;

        Set<Integer> set = new HashSet<>();

        for(int num : nums){
            if(set.add(num) == false) dup = num;
        }

        for(int i = 1; i <= n; i++){
            if(!set.contains(i)){
                lost = i;
                break;
            }
        }

        return new int[]{dup, lost};
    }
}