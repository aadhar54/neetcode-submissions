class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        // make a map for nums1 el to index
        Map<Integer, Integer> nums1Map = new HashMap<>();

        for(int i = 0; i < nums1.length; i++){
            nums1Map.put(nums1[i], i);
        }

        int res[] = new int[nums1.length];
        Arrays.fill(res, -1);

        Stack<Integer> monoDecStack = new Stack<Integer>();
        // only elements in the nums1 will ever go in the stack so every time something is popped we have an answer

        for(int num : nums2){
            while(!monoDecStack.isEmpty() && num > monoDecStack.peek()){
                int nums1El = monoDecStack.pop();
                int resIdx = nums1Map.get(nums1El);
                res[resIdx] = num;
            }

            if(nums1Map.containsKey(num)){
                monoDecStack.push(num);
            }
        }

        return res;
    }
}