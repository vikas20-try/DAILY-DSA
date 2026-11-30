class Solution {
    public int minDistance(String word1, String word2) {
        int m = word1.length();
        int n = word2.length();

        //making dp
        int[][] dp = new int[m+1][n+1];
        //initilizing the dp
        for(int i = 1 ; i <=m ;i++) dp[i][0] = i;
        for(int j = 1 ; j <=n ;j++) dp[0][j] = j;
        //going through the loop
        for(int i = 1 ; i <=m ;i++){
            for(int j = 1 ; j <= n ;j++){
                if(word1.charAt(i-1) == word2.charAt(j-1)){
                    dp[i][j]= dp[i-1][j-1] ; //copy from topleft since it is same 
                }
                else{
                    //minimum btw these will be
                    int top = dp[i-1][j];
                    int topleft = dp[i-1][j-1];
                    int left = dp[i][j-1];
                    dp[i][j] = Math.min(topleft,Math.min(top,left)) + 1;
                }
            }
        }
        return dp[m][n];
    }
}