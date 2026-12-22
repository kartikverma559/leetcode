class Solution {
    public int uniquePaths(int m, int n) {

        int[][] dp = new int[m][n];
        for(int i=0;i<m;i++)
        {
            for(int j=0;j<n;j++)
            {
                dp[i][j] = -1;
            }
        }
        return func(0,0,m,n,dp);
    }

    int func(int i,int j,int m,int n,int[][] dp)
    {
        if(i==m-1 && j==n-1) return 1;

        if(dp[i][j]!=-1) return dp[i][j];
        int x=0 , y=0;
        if(i<m-1) x = func(i+1,j,m,n,dp);
        if(j<n-1) y = func(i,j+1,m,n,dp);

        return dp[i][j]=x+y; 
    }
}