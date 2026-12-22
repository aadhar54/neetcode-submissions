class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        Set<List<Integer>> listOfTriplets = new HashSet<>();

        for(int i = 0; i < nums.length; i++){
            int a = nums[i];

            int target = 0 - a;
            Set<Integer> set = new HashSet<>();
            for(int j = i+1; j< nums.length; j++){
                int b = nums[j];
                int c = target - b;

                //System.out.println("a="+a+" ,b="+b+" ,c="+c+" , SET="+set);
                
                if(set.contains(c)){
                    listOfTriplets.add(List.of(a,b,c));
                    set.add(b);
                    continue;
                }else{
                    set.add(b);
                }
            }
        }

        return new ArrayList<>(listOfTriplets);
    }
}