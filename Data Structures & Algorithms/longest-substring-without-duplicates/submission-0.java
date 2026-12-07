class Solution {
    public int lengthOfLongestSubstring(String s) {
        HashSet<Character> set = new HashSet<Character>();
        int len = 0;
        int start=0;
        for(int end=0;end<s.length();end++){
            if(!set.contains(s.charAt(end))){
                set.add(s.charAt(end));
            }
            else{
                len=Math.max(end-start,len);
                while(start<s.length()&&(set.contains(s.charAt(end)))){
                    set.remove(s.charAt(start));
                    start++;
                }
                set.add(s.charAt(end));
            }
        }
        if(set.size()!=0){
            len=Math.max(set.size(),len);
        }
        return len;
    }
}