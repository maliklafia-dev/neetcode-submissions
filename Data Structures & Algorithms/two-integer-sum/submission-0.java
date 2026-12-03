class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> secondPart = new HashMap<>();

        for(int i = 0; i < nums.length; i++) {
            int rest = target - nums[i];
            if(!secondPart.containsKey(rest)) {
                secondPart.put(nums[i], i);
            } else {
                return new int[] {secondPart.get(rest), i};
            }
        }
        return new int[] {};
    }
}
