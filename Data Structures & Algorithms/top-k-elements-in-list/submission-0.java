class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            map.merge(nums[i], 1, Integer::sum);
        }
        PriorityQueue<Map.Entry<Integer,Integer>> pq = new PriorityQueue<>(Map.Entry.comparingByValue(Comparator.reverseOrder()));
        pq.addAll(map.entrySet());
        int[] ans = new int[k];
        for (int i = 0 ; i < k ; i++) {
            ans[i] = (int)pq.poll().getKey();
        }
        return ans;
    }
}