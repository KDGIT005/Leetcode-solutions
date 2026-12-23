class Solution {
    public int numberOfSubstrings(String s) {
        int n = s.length();
        HashMap<Character , Integer> map = new HashMap<>();
        int l = 0;
        int cnt = 0;
        for(int r = 0; r<n; r++){
            char ch = s.charAt(r);
            map.put(ch , map.getOrDefault(ch , 0)+1);
            while(map.containsKey('a') && map.containsKey('b') && map.containsKey('c')){
                cnt += n -r;
                map.put(s.charAt(l) , map.get(s.charAt(l)) - 1);
                if(map.get(s.charAt(l)) == 0){
                    map.remove(s.charAt(l));
                }
                l++;
            }
        }
        return cnt;
    }
}