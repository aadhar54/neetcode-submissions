class Solution {
    public List<List<Integer>> findDifference(int[] nums1, int[] nums2) {
        Set<Integer> arr1Set = new HashSet<Integer>();
        Set<Integer> arr2Set = new HashSet<Integer>();

        for(int num : nums1){
            arr1Set.add(num);
        }

        List<Integer> arr2Distinct = new ArrayList<>();;
        for(int num : nums2){
            if(!arr1Set.contains(num) && !arr2Distinct.contains(num)){
                arr2Distinct.add(num);
            }
        }

        for(int num : nums2){
            arr2Set.add(num);
        }

        List<Integer> arr1Distinct = new ArrayList<>();;
        for(int num : nums1){
            if(!arr2Set.contains(num) && !arr1Distinct.contains(num)){
                arr1Distinct.add(num);
            }
        }

        return List.of(arr1Distinct, arr2Distinct);
    }
}