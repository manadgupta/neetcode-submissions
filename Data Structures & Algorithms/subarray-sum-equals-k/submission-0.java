class Solution {
    public int subarraySum(int[] nums, int k) {
        HashMap<Integer,Integer> map = new HashMap<>();
        int ans = 0;
        map.put(0,1);
        int sum = 0;
        for (int num: nums) {
            sum = sum+num;
            if(map.containsKey(sum-k)){
                ans+=map.get(sum-k);
            }
            map.merge(sum, 1, Integer::sum);
        }
        return ans;
    }
}