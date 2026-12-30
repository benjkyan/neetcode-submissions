class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer,  Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            if (map.containsKey(target - nums[i])) {
                int j = map.get(target - nums[i]);
                if (i != j) {
                    // j has lower index
                    return new int[]{j, i};
                }
            }
            //maps number to index value if complement not found
            map.put(nums[i], i);
        }

        //dummy return value
        return new int[]{};
    }
}
