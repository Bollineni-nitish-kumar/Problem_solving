class Solution {
    public int numDecodings(String s) {
        int[] dp =new int[s.length()];
        Arrays.fill(dp,-1);
        return decode(0,s,dp);
    }

    private int decode(int index,String s,int[] dp){
        if(index > s.length()){
            return 0;
        }
        if(index == s.length()){
            return 1;
        }
        char ch = s.charAt(index);
        if(ch == '0'){
            return 0;
        }

        if(dp[index]!=-1){
            return dp[index];
        }

        int scWays = decode(index+1,s,dp);
        int dcWays = 0;

        if(index+1 < s.length()){
            String doubleDigit = s.substring(index,index+2);
            Integer doubleDigitNum = Integer.parseInt(doubleDigit);
            if(doubleDigitNum <=26){
                dcWays = decode(index+2,s,dp);
            }
        }
        return dp[index]=scWays+dcWays;



    }


}
