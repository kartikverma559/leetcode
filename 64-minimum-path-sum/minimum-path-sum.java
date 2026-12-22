class Solution {
    public int minPathSum(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        int[][] dp = new int[m][n];
        for(int i =0;i<m;i++)
        {
            for(int j=0;j<n;j++)
            {
                dp[i][j]=-1;
            }
        }
        return func(0,0,m,n,grid,dp);
    }

    int func(int i,int j , int m,int n , int[][] grid,int[][] dp)
    {
        if(i==m-1 && j==n-1) return grid[i][j];
        if(dp[i][j]!=-1) return dp[i][j];

        int x=Integer.MAX_VALUE,y=Integer.MAX_VALUE;

        if(i<m-1) x = grid[i][j]+func(i+1,j,m,n,grid,dp);
        if(j<n-1) y = grid[i][j]+func(i,j+1,m,n,grid,dp);

        return dp[i][j]=Math.min(x,y); 
    }
}