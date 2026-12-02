class Solution {
    public boolean hasDuplicate(int[] nums) {
        HashSet<Integer> existIn = new HashSet();
        for(int i : nums) {
            if(!existIn.add(i)) {
             return true;
            }
        }
        return false;
    }
}