class Solution {
    public List<Integer> majorityElement(int[] nums) {
        List<Integer> list = new ArrayList<Integer>();
        int count1 = 0;
        int count2 = 0;
        int val1 = Integer.MIN_VALUE;
        int val2 = Integer.MAX_VALUE;
        for(int i=0;i<nums.length;i++){
            if(val1==nums[i]){
                count1++;
            }
            else if(val2==nums[i]){
                count2++;
            }
            else if(count1==0){
                val1=nums[i];
                count1++;
            }
            else if(count2==0){
                val2=nums[i];
                count2++;
            }
            else{
                count1--;
                count2--;
            }
        }
        count1=0;
        count2=0;
        for(int i=0;i<nums.length;i++){
            if(val1==nums[i]){
                count1++;
            }
            else if(val2==nums[i]){
                count2++;
            }
        }
        if(count1>(nums.length/3)){
            list.add(val1);
        }
        if(count2>(nums.length)/3){
            list.add(val2);
        }
        return list;
    }
}