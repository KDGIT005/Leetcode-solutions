class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int n = bulbs.size();
        HashMap<Integer , Integer> map = new HashMap<>();
        for(int i = 0; i<n; i++){
            map.put(bulbs.get(i), map.getOrDefault(bulbs.get(i) , 0)+1);
        }
        ArrayList<Integer> list = new ArrayList<>();
        for(int x  : map.keySet()){
            if(map.get(x) % 2 != 0){
                list.add(x);
            }
        }
        Collections.sort(list);
        return list;
    }
}