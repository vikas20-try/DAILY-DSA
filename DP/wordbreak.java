class Solution {
    public boolean wordBreak(String s, List<String> wordDict) {
        //making the hashset to search
        Set<String> wordSet = new HashSet<>(wordDict);
        //find max len
        int maxLen = 0;
        for(String word : wordDict){
            maxLen = Math.max(maxLen,word.length());
        }
        int n = s.length();
        //making the boolean dp
        boolean[] dp = new boolean[n+1]; // 1 extra for empty string ""
        //going through the arr
        dp[0] = true;
        for(int i = 1; i <= n ;i++){
            for(int j = i-1 ; j >= Math.max(0,i-maxLen);j--){
                //checking can we make substring 
                if(dp[j] && wordSet.contains(s.substring(j,i))){
                    dp[i] = true;
                    break;
                }

            }
        }
        return dp[n];
            }
}