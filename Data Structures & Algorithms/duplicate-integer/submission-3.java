class Solution {
    public boolean hasDuplicate(int[] nums) {
        Map<Integer,Integer> hs = new HashMap<>();
        for(Integer i : nums) {
            if(hs.containsKey(i)) {
                return true;
            } else {
                hs.put(i, 1);
            }
        }
        return false;
    }
}