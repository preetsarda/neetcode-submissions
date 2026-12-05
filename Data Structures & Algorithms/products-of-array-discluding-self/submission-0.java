class Solution {
    public int[] productExceptSelf(int[] nums) {
        int[] fw = new int[nums.length];
        int[] bw = new int[nums.length];
        int fwp = 1;
        int bwp = 1;
        for(int i = 0 ; i < nums.length; i++) {
            fw[i] = fwp;
            bw[nums.length - i - 1] = bwp;
            fwp *= nums[i];
            bwp *= nums[nums.length - i - 1];
        }
        for(int i = 0; i< nums.length;i++){
            nums[i] = fw[i] * bw[i];
        }
        return nums;
    }
}