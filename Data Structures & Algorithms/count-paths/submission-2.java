class Solution {
    public int uniquePaths(int m, int n) {
        int[][] dp = new int[m+1][n+1];

        for(int i=m-1;i>=0;i--){
            for(int j=n-1;j>=0;j--){
                if(i==m-1 &&j==n-1){
                    dp[m-1][n-1]=1;
                    continue;
                }
                int down = dp[i+1][j];
                int right = dp[i][j+1];

                dp[i][j] = down+right;
            }
        }
        return dp[0][0];
    }

    private int uqPaths(int cr,int cc,int r,int c,int[][] dp){
        if(cr == r || cc == c){
            return 0;
        }

        if(cr == r-1 && cc == c-1){
            return 1;
        }
        if(dp[cr][cc] !=-1){
            return dp[cr][cc];
        }

        int down = uqPaths(cr+1,cc,r,c,dp);
        int right = uqPaths(cr,cc+1,r,c,dp);

        return dp[cr][cc] = down+right;

    }
}
