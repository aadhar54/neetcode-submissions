class Solution {
    public int removeElement(int[] nums, int val) {
        List<Integer> list = new ArrayList<>();

        for(int num : nums){
            if(num != val){
                list.add(num);
            }
        }

        for(int i = 0; i < list.size(); i++){
            int num = list.get(i);

            nums[i] = num;
        }

        return list.size();
    }
}