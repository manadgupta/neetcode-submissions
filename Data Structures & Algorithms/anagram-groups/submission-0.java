class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<HashMap<Character,Integer>,ArrayList<String>> map = new HashMap<HashMap<Character,Integer>,ArrayList<String>>();
        for(int i=0;i<strs.length;i++){
            HashMap<Character,Integer> temp = new HashMap<Character,Integer>();
            for(int j=0;j<strs[i].length();j++){
                temp.put(strs[i].charAt(j),temp.getOrDefault(strs[i].charAt(j),0)+1);
            }
            if(map.containsKey(temp)){
                map.get(temp).add(strs[i]);
            }
            else{
                ArrayList<String> list = new ArrayList<String>();
                list.add(strs[i]);
                map.put(temp,list);
            }
        }
        List<List<String>> ans = new ArrayList<List<String>>();
        for(ArrayList<String> temp: map.values()){
            ans.add(temp);
        }
        return ans;
    }
}