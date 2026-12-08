class Solution {
    public boolean wordBreak(String s, List<String> wordDict) {
        Map<Integer,Map<String, Boolean>> dp = new HashMap<>();
        return func(0,"",s,wordDict,dp);
    }

    private boolean func(int index,String currWord,String target,List<String> words,Map<Integer,Map<String, Boolean>> dp){
        if(index > words.size()){
             return false;
        }
        if((!currWord.equals(target) && index== words.size()) || (!currWord.isEmpty() && !target.startsWith(currWord)) || currWord.length()>target.length()){
            return false;
        }
        if(currWord.equals(target)){
            return true;
        }
        if(dp.containsKey(index)){
            Map<String,Boolean> currWordStatus = dp.get(index);
            if(currWordStatus.containsKey(currWord)){
                return currWordStatus.get(currWord);
            }
        }

        for(int i=0;i<words.size();i++){
            boolean result = func(i,currWord+""+words.get(i),target,words,dp);
            if(result){
                return true;
            }
        }
        Map<String,Boolean> currWordStatus = new HashMap<>();
        if(dp.containsKey(index)){
            currWordStatus = dp.get(index);
        }
        currWordStatus.put(currWord,false);
        dp.put(index,currWordStatus);
        return false;
    }
}
