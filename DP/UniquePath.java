class Solution {
    public int uniquePaths(int m, int n) {
        //in the qs 
        // robot have 2 option right or bottom 
        // same as the claimbing stairs problem
        // here we check number of ways to reach the top and left 
        int[][] dp = new int[m][n];

        //going thorugh the grid 
        for(int i = 0; i < m;i++){
            for(int j =0 ; j < n ;j++){
                //if in first row or colum possible ways to reach it will going to be 1 
                if(i == 0 || j ==0) dp[i][j] = 1;
                else{
                    dp[i][j] = dp[i][j-1]+dp[i-1][j];
                }
            }
        }
        return dp[m-1][n-1]; //last 
    }
}