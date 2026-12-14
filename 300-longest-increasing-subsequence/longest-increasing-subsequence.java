class Solution {
    public int lengthOfLIS(int[] nums) {
        int[] dp=new int[nums.length];
        Arrays.fill(dp, 1);
        int ans=1;
        for(int j=0;j<nums.length;j++){
        for(int i=0;i<j;i++){
            if(nums[j]>nums[i]) dp[j]=Math.max(dp[j],dp[i]+1);
        }
        ans=Math.max(ans,dp[j]);
        }
       return ans;
    }
}