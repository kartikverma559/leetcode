class Solution {
    public int rob(int[] nums) {
        int n = nums.length;

        if(n==1) return nums[0];
        int[] dp1 = new int[n];
        int[] dp2 = new int[n];
        
        Arrays.fill(dp1,-1);
        Arrays.fill(dp2,-1);

        int x = func(0,n-1,nums,dp1);
        int y = func(1,n,nums,dp2);

        return Math.max(x,y);
    }

    int func(int i,int n , int[] nums,int[] dp)
    {
        if(i>=n) return 0;

        if(dp[i]!=-1) return dp[i];
        int x=0,y=0;

        x = nums[i]+func(i+2,n,nums,dp);
        y = func(i+1,n,nums,dp);

        return dp[i]=Math.max(x,y);
        
    }
}