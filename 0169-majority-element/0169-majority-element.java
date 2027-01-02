class Solution {
    public int majorityElement(int[] nums) {
        HashMap<Integer, Integer> mpp = new HashMap<>();

        for(int x: nums)
        {
            mpp.put(x, mpp.getOrDefault(x, 0) + 1);
        }
        int n = nums.length;
        for(int key : mpp.keySet())
        {
            if(mpp.get(key) > n/2) return key;
        }
        return -1;
    }
}