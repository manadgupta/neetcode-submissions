class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int ans = Integer.MAX_VALUE;
        int i = 0; int j = 0;
        int sum = 0;
        while (j < nums.length) {
            while (sum < target && j<nums.length) {
                sum = sum + nums[j];
                j++;
            }
            while (sum >= target && i<=j) {
                ans = Math.min(ans, j-i);
                sum = sum - nums[i];
                i++;

            }
        }
        return ans==Integer.MAX_VALUE ? 0 : ans;
    }
}