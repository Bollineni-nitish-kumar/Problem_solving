class Solution {
    public int numDecodings(String s) {
        int len = s.length();
        int[] dp =new int[len+1];
        dp[len]=1;
        if(s.charAt(len-1) !='0'){
            dp[len-1]=1;
        }
        for(int i=len-2;i>=0;i--){
            if(s.charAt(i)!='0'){
                int scWays = dp[i+1];
                int dcWays =0;
                String doubleDigit = s.substring(i,i+2);
                Integer doubleDigitNum = Integer.parseInt(doubleDigit);
                if(doubleDigitNum <=26){
                    dcWays = dp[i+2];
                }
                dp[i]=scWays+dcWays;

            }
        }
        return dp[0];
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
