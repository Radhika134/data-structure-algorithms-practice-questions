class Solution {
    public int rob(int[] nums) {
        int[] dp = new int[nums.length];
        Arrays.fill(dp, -1);

        return solve(nums, dp, nums.length-1);
    }
    public int solve(int[] nums, int[]dp, int n)
    {
        if(n == 0) return nums[n];
        if(n < 0) return 0;

        if(dp[n] != -1) return dp[n];

        int pick = nums[n] + solve(nums, dp, n-2);

        int notpick = 0 + solve(nums, dp, n-1);

        return dp[n] = Math.max(pick, notpick);
    }
}