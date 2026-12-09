class Solution {
    public int lengthOfLIS(int[] nums) {
        int[][] dp = new int[nums.length][nums.length+1];
        for(int[] arr : dp){
            Arrays.fill(arr,-1);
        }
        return lenOfLIS(0,-1,nums,dp);
    }


    private int lenOfLIS(int index,int prevIndex,int[] nums,int[][] dp){
        if(index == nums.length){
            return 0;
        }
        
        if(dp[index][prevIndex+1]!=-1){
            return dp[index][prevIndex+1];
        }
        int include =0;
        if(prevIndex==-1 || nums[index] > nums[prevIndex]){
           include = 1+ lenOfLIS(index+1,index,nums,dp);
        }

        int notInclude = 0+lenOfLIS(index+1,prevIndex,nums,dp);
        
        return dp[index][prevIndex+1] = Math.max(include,notInclude);
    }
}
