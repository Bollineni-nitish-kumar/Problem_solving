class Solution {
    public int maxProduct(int[] nums) {
        int len = nums.length;
        
        int prevMin = nums[0];
        int prevMax = nums[0];
        int maxSoFar = nums[0];

        for(int i=1;i<len;i++){
            int curr = nums[i];

            int minHere=Math.min(curr, Math.min(curr*prevMin,curr*prevMax));
            int maxHere=Math.max(curr,Math.max(curr*prevMin,curr*prevMax));
            prevMin = minHere;
            prevMax = maxHere;

            maxSoFar = Math.max(maxSoFar,maxHere);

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
