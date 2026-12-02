class Solution {
    public boolean isPalindrome(String t) {
        if(t.isEmpty()) {
            return true;
        }
        int start = 0;
        int end = t.length()-1;
        while (start <= end) {
            char s = t.charAt(start);
            char e = t.charAt(end);
            if (!Character.isLetterOrDigit(s)){
                start++;
            } else if (!Character.isLetterOrDigit(e)) {
                end--;
            } else {
                if(Character.toLowerCase(s) != Character.toLowerCase(e)) {
                    return false;
                }
                start++;
                end--;
            }
        }
        return true;
    }
}