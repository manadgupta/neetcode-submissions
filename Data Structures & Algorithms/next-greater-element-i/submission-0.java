class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        HashMap<Integer,Integer> array2Map = new HashMap<Integer,Integer>();
        Stack<Integer> stac = new Stack<Integer>();
        for (int i = nums2.length-1 ; i>=0 ; i--) {
            while(stac.empty()!=true && nums2[i]>stac.peek()) {
                stac.pop();
            }
            int ans = stac.empty() ? -1 : stac.peek();   
            array2Map.put(nums2[i],ans);
            stac.push(nums2[i]);
        }
        int[] ans = new int[nums1.length];
        for (int i = 0; i<nums1.length; i++) {
            ans[i] = array2Map.get(nums1[i]);
        }
        return ans;
    }
}