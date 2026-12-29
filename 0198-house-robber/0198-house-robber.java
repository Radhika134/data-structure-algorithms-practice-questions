class Solution {
    public int rob(int[] nums) {
        int n = nums.length;
        if(n == 1) return nums[0];

        int prev = Math.max(nums[1], nums[0]); //i-1
        int prev2 =  nums[0]; //i-2;
        int curr = 0;

        for(int i=2; i<n; i++)
        {
            int pick = nums[i] + prev2;
            int notpick = 0 + prev;

            curr = Math.max(pick, notpick);

            prev2 = prev;
            prev = curr;
        }
        return prev;
    }
}