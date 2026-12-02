class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        int n = nums.length;
        List<List<Integer>> solution = new ArrayList<List<Integer>>();
        for (int i = 0 ; i < n-2 ; i++ ){
            if(i > 0 && nums[i] == nums[i - 1]) continue;
            int k = 0 - nums[i];
            int left = i+1;
            int right = n-1;
            while (left < right) {
                if (nums[left] + nums[right] > k) {
                    right--;
                } else if (nums[left] + nums[right] < k) {
                    left++;
                } else {
                    List<Integer> s = new ArrayList<>(List.of(nums[i],nums[left],nums[right]));
                    solution.add(s);
                    left++;
                    right--;
                    while(left < right && nums[left] == nums[left - 1]){
                        left++;
                    }
                    while(left < right && nums[right] == nums[right + 1]){
                        right--;
                    }
                }
            }
        }
        return solution;
    }
}