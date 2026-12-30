class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer,  Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            //maps number to index value for all numbers in array
            map.put(nums[i], i);
        }

        //look to see if map contains a num's complement
        for (int i = 0; i < nums.length; i++) {
            if (map.containsKey(target - nums[i])) {
                int j = map.get(target - nums[i]);
                if (i != j) {
                    // we will always discover index i before j
                    return new int[]{i, j};
                }
            }
        }

        //dummy return value
        return new int[]{};
    }
}
