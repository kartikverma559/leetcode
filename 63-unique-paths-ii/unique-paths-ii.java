class Solution {
    public int uniquePathsWithObstacles(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        int[][] dp = new int[m][n];
        for(int i=0;i<m;i++)
        {
            for(int j=0;j<n;j++)
            {
                dp[i][j]=-1;
            }
        }
        return func(0,0,m,n,grid,dp);
    }

    int func(int i,int j,int m,int n,int[][] grid,int[][] dp)
    {
        if(grid[i][j]==1) return 0;
        if(i==m-1 && j==n-1) return 1;

        if(dp[i][j]!=-1) return dp[i][j];
        int x=0,y=0;

        if(grid[i][j]==0 && i<m-1) x=func(i+1,j,m,n,grid,dp);

        if(grid[i][j]==0 && j<n-1) y=func(i,j+1,m,n,grid,dp);

        return dp[i][j]=x+y;
    }
}