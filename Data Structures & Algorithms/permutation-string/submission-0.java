class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int len = s1.length();
        int[] charArr = new int[26];
        for (int i = 0; i < len; i++){
            charArr[s1.charAt(i)-'a']++;
        }

        for (int i = 0; i < s2.length(); i++) {
            int win = 0;
            int j = i;
            int[] charArr2 = new int[26];
            while(win < len && j < s2.length()) { 
                charArr2[s2.charAt(j)-'a']++;
                win++; j++;
            }
            if(Arrays.equals(charArr2, charArr)) return true;
        }
        return false;
    }
}