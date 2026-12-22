class Solution {

    int func(int i ,int n , int[] dp)
    {
        if(i==n) return 1;

        if(dp[i]!=-1) return dp[i];


        int x , y =0;

        x=func(i+1,n,dp);

        if(i<n-1) y=func(i+2,n,dp);

        return dp[i]=x+y;
    }
    public int climbStairs(int n) {
        int[] dp = new int[n];
        Arrays.fill(dp,-1);

        return func(0,n,dp);
    }
}