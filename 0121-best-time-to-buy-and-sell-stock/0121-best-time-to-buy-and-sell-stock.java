class Solution {
    public int maxProfit(int[] nums) {
        int cm=0,profit=0;
        int l=0;
        for(int r=1;r<nums.length;r++){
            if(nums[l]>nums[r]){
                l=r;
            }
            else{
                cm=nums[r]-nums[l];
                profit=Math.max(profit,cm);
            }
        }
        return profit;
    }
}