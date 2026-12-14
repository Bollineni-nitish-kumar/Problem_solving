class Solution {
    public int longestCommonSubsequence(String text1, String text2) {
        int[][] dp = new int[text1.length()][text2.length()];
        for(int[] a:dp){
            Arrays.fill(a,-1);
        }
        return lcs(0,0,text1.length(),text2.length(),text1,text2,dp);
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
