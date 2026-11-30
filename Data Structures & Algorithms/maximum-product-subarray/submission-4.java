class Solution {
    public int maxProduct(int[] nums) {
        int len = nums.length;
        int[] minDP = new int[len];
        int[] maxDP = new int[len];
        
        minDP[0] = nums[0];
        maxDP[0] = nums[0];
        int maxSoFar = nums[0];

        for(int i=1;i<len;i++){
            int curr = nums[i];

            minDP[i]=Math.min(curr, Math.min(curr*minDP[i-1],curr*maxDP[i-1]));
            maxDP[i]=Math.max(curr,Math.max(curr*minDP[i-1],curr*maxDP[i-1]));

            maxSoFar = Math.max(maxSoFar,maxDP[i]);

        }
        
        return maxSoFar;
    }

/*
    private int[] mps(int ind, int[] nums){
        if(ind == 0){
            return new int[]{nums[0],nums[0]};
        }

        int[] prev = mps(ind-1,nums);
        int curr = nums[ind];

        int minHere = Math.min(curr, Math.min(curr*prev[0],curr*prev[1]));
        int maxHere = Math.max(curr,Math.max(curr*prev[0],curr*prev[1]));

        maxSoFar = Math.max(maxSoFar,maxHere);

        return new int[]{minHere,maxHere};
    }
    */
}
