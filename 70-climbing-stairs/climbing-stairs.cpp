class Solution {
public:
    
    int func(int i , int n, vector<int>&dp)
    {
        if(i==n) return 1;

        if(dp[i]!=-1)
            return dp[i];

        int x =0;
        int y =0;

        x = func(i+1,n, dp);

        if(i<n-1) y=func(i+2,n, dp);

        return dp[i] = x+y;
    }
    int climbStairs(int n) 
    {
        vector<int>dp(n, -1);
        return func(0,n, dp);
    }
};