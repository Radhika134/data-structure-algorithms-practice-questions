class Solution {
    public int climbStairs(int n) {
        if(n == 0 || n == 1) return 1;
        int prev = 1;   //dp[i-1]
        int prev2 = 1;  //dp[i-2]
        int curr = 0;

        

        for(int i = 2; i<=n; i++)
        {
            curr = prev + prev2;
            prev2 = prev;
            prev = curr;
        }
        return curr;
    }
}