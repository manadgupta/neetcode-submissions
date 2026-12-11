class Solution {
    public String minWindow(String s, String t) {
        int lenT = t.length();
        int lenS = s.length();
        int bestLen = Integer.MAX_VALUE;
        String ans = "";
        Map<Character,Integer> mapT = new HashMap<Character,Integer>();
        Map<Character,Integer> mapS = new HashMap<Character,Integer>();
        for (int i = 0; i<lenT; i++) {
            mapT.merge(t.charAt(i), 1, Integer::sum);
        }
        int matchCount = 0;
        int i = 0;
        int j = 0;
        int bestStart = 0;
        while(j<lenS || matchCount == lenT) {
            if(matchCount<lenT){
                mapS.merge(s.charAt(j), 1, Integer::sum);
                if (mapT.containsKey(s.charAt(j)) && mapS.get(s.charAt(j)) <=  mapT.get(s.charAt(j))) {
                    matchCount++;
                }
                j++;
            } else {
                if (j - i < bestLen) {
                    bestLen = j - i;
                    bestStart = i;
                }
                char remove = s.charAt(i);
                
                if (mapT.containsKey(remove) && mapS.containsKey(remove) && mapS.get(remove) <=  mapT.get(remove)) {
                    matchCount--;
                }
                mapS.computeIfPresent(remove, (k,v) -> v>1 ? v-1 : null);
                i++;
            }
        }
        return bestLen == Integer.MAX_VALUE ? "" : s.substring(bestStart, bestStart + bestLen);
    }
}