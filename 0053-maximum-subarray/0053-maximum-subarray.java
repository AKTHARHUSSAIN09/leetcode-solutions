class Solution {
    public int maxSubArray(int[] nums) {
        /*int cs=nums[0];
        int ms=nums[0];
        for(int i=1;i<nums.length;i++){
            cs=Math.max(nums[i],nums[i]+cs);
            ms=Math.max(cs,ms);
        }
        return ms;*/
        int max = Integer.MIN_VALUE;
        int sum = 0;
        //int ansStart = -1, ansEnd = -1;
        int start = 0;

        for (int i = 0; i < nums.length; i++) {
            //if (sum == 0) start = i;
            sum += nums[i];
            if (sum > max) {
                max = sum;
            //    ansStart = start;
            //    ansEnd = i;
            }
            if (sum < 0) {
                sum = 0;
            }
        }
        return max;
    }
}
