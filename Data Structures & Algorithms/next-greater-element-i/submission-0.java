class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        

        Map<Integer, Integer> nums1Map = new HashMap<>();
        int res[] = new int[nums1.length];

        for(int i = 0; i < nums1.length; i++){
            nums1Map.put(nums1[i], i);
        }

        for(int j = 0; j < nums2.length; j++){
            int num = nums2[j];

            if(nums1Map.containsKey(num)){
                int resIdx = nums1Map.get(num);
                // find the next greater of num in nums2
                for(int k = j+1; k < nums2.length; k++){
                    if(nums2[k] > num){
                        res[resIdx] = nums2[k];
                        break;
                    }

                    if(k == nums2.length -1){
                        res[resIdx] = -1;
                    }
                }

                if(j == nums2.length - 1){
                    res[resIdx] = -1;
                }
            }

        }

        return res;
    }
}