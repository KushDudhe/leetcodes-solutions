class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        HashMap<Integer,String> map = new HashMap<>();
        for(int i:bulbs) {
            if(map.containsKey(i)) {

            if(map.get(i).equals("off")) {
                map.put(i,"on");
            } else {
                map.put(i,"off");
            }
            } else {

            map.put(i,"on");
            }
        }
        List<Integer> ans = new ArrayList<>();
        for(int i:bulbs) {
            if(map.get(i).equals("on") && !ans.contains(i)) {
                ans.add(i);
        }
        }
        Collections.sort(ans);
        return ans;
    }
}