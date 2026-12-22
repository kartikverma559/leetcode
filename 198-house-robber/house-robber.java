class Solution {
    public int rob(int[] nums) {
        int n = nums.length;

        int[] dp = new int[n];
        Arrays.fill(dp,-1);
        return func(0,n,nums,dp);
    }

    int func(int i,int n ,int[] nums,int[] dp)
    {
        if(i>=n) return 0;

        if(dp[i]!=-1) return dp[i];
        int x=0,y=0;

        x = nums[i]+func(i+2,n,nums,dp);
        y = func(i+1,n,nums,dp);

        return dp[i]=Math.max(x,y);
    }
}