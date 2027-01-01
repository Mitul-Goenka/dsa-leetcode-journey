class Solution {
    public int minCostClimbingStairs(int[] cost) {
        int n = cost.length;
        int[] dp = new int[n];
        for(int i=0;i<n;i++){
            Arrays.fill(dp , -1);
        }
        int res1 = fun(cost , 0 , n , dp);
        int res2 = fun(cost , 1 , n , dp);
        return Math.min(res1,res2);
    }
    public int fun(int[] cost , int i , int n , int[] dp){
        if(i==n || i==n+1){
            return 0;
        }
        if(dp[i]!=-1){
            return dp[i];
        }
        int c1 = cost[i] + fun(cost , i+1 , n , dp);
        int c2 = cost[i] + fun(cost , i+2 , n , dp);
        dp[i] = Math.min(c1 , c2);
        return dp[i];
    }
}