class Solution {
    public int firstMissingPositive(int[] nums) {
        for (int i=0; i<nums.length; i++) {
            if(nums[i]<0){
                nums[i]=0;
            }
        }
        for (int i=0; i<nums.length; i++) {
            int index = Math.abs(nums[i])-1;
            if (index>=0 && index<nums.length && nums[index]>0) {
                nums[index]=nums[index]*(-1);
            } else if (index>=0 && index<nums.length && nums[index]==0){
                nums[index]=(-1)*nums.length;
            }
        }

        for(int i=1;i<=nums.length;i++) {
            if(nums[i-1]>=0) {
                return i;
            }
        }
        return nums.length+1;
    }
}