class Solution {
    public boolean isAnagram(String s, String t) {
        Map<Character, Integer> map = new HashMap<>();
        if (s.length() != t.length()) {
            return false;
        }
        for (int i=0; i<s.length(); i++) {
            map.merge(s.charAt(i), 1, Integer::sum);
        }
        for (int i=0; i<t.length(); i++) {
            Character c = t.charAt(i);
            if (!map.containsKey(c)) {
                return false;
            }
            if (map.get(c) == 1) {
                map.remove(c);
            } else {
                map.put(c, map.get(c)-1);
            }
        }
        if (map.size() != 0) {
            return false;
        }
        return true;
    }
}