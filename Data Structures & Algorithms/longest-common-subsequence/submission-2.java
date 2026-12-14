class Solution {
    public int longestCommonSubsequence(String text1, String text2) {
        int[][] dp = new int[text1.length()+1][text2.length()+1];

        for(int i=text1.length()-1;i>=0;i--){
            for(int j=text2.length()-1;j>=0;j--){
                if(text1.charAt(i) == text2.charAt(j)){
                    dp[i][j]= 1+ dp[i+1][j+1];
                }else{
                    int include = dp[i][j+1];
                    int notInclude=dp[i+1][j];

                    dp[i][j]=Math.max(include,notInclude);
                }
            }
        }

        
        return dp[0][0];
    }

    private int lcs(int idx1,int idx2,int l1,int l2,String s1,String s2,int[][] dp){
          if(idx1 == l1 || idx2 == l2){
            return 0;
          }
          if(dp[idx1][idx2]!=-1){
            return dp[idx1][idx2];
          }

          if(s1.charAt(idx1)== s2.charAt(idx2)){
            return dp[idx1][idx2]= 1+ lcs(idx1+1,idx2+1,l1,l2,s1,s2,dp);
          }else{
            int include = lcs(idx1,idx2+1,l1,l2,s1,s2,dp);
            int notInclude=lcs(idx1+1,idx2,l1,l2,s1,s2,dp);

            return dp[idx1][idx2]=Math.max(include,notInclude);
          }
    }
}
