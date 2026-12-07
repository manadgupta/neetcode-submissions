class Solution {
    public int characterReplacement(String s, int k) {
        int start = 0;
        int[] freq = new int[26];
        int maxLen = 0;
        int right = 0;
        int ans = 0;
        while(right < s.length()) {
            freq[s.charAt(right) - 'A']++;
            maxLen = Math.max(maxLen, freq[s.charAt(right) - 'A']);

            if ((right - start + 1) - maxLen > k) {
                freq[s.charAt(start)-'A']--;
                start++;
            }

            ans = Math.max(ans, right-start+1);
            right++;
        }
        return ans;
    }
}