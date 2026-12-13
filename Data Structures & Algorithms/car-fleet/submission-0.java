class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        List<Pair<Integer,Integer>> carPos = new ArrayList<>();
        for(int i=0;i<position.length;i++){
            carPos.add(new Pair<>(position[i], speed[i]));
        }
        carPos.sort((a, b) -> Integer.compare(a.getKey(), b.getKey()));
        float lastTime = 0;
        int ctr = 0;
        for (int i=carPos.size()-1;i>=0;i--) {
            float time = (float)(target-carPos.get(i).getKey())/carPos.get(i).getValue();
            System.out.println(time);
            if (time > lastTime) {
                ctr++;
                lastTime = time;
            }
        }
        return ctr;
    }
}