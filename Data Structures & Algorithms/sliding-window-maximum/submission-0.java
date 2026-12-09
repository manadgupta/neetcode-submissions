class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        Deque<Integer> dq = new ArrayDeque<>();
        int n = nums.length;
        int[] ans = new int[n-k+1];

        for (int i = 0; i < n; i++) {
            // remove first added if size is more
            if (!dq.isEmpty() && dq.peekFirst() <=i-k ){
                dq.pollFirst();
            }

            // if new is greater than top then remove till new less than top
            while(!dq.isEmpty() && nums[dq.peekLast()] < nums[i]) {
                dq.pollLast();
            }

            //add at end of deque
            dq.addLast(i);

            // if i>= k-1 -> add
            if (i >= k-1 ){
                ans[i-k+1] = nums[dq.peekFirst()];
            }
        }
        return ans;
    }
}
