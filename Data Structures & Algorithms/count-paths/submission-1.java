class Solution {
    public int uniquePaths(int m, int n) {
        int[][] dp = new int[m][n];
        for(int[] arr : dp){
            Arrays.fill(arr,-1);
        }
        return uqPaths(0,0,m,n,dp);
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
