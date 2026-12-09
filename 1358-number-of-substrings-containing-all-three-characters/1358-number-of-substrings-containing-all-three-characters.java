class Solution {
    public int numberOfSubstrings(String s) {
        int n = s.length();
        HashMap<Character , Integer> map = new HashMap<>();
        int ans = 0;
        int l = 0;
        for(int r = 0; r<n; r++){
            map.put(s.charAt(r) , map.getOrDefault(s.charAt(r) , 0)+1);
            while(map.containsKey('a') && map.containsKey('b') && map.containsKey('c')){
                ans += n-r;
                map.put(s.charAt(l) , map.get(s.charAt(l)) - 1);
                if(map.get(s.charAt(l)) == 0){
                    map.remove(s.charAt(l));
                }
                l++;
            }
        }
        return ans;
    }
}