class Solution {
    public int characterReplacement(String s, int k) {
        int n = s.length();
        HashMap<Character , Integer > map = new HashMap<>();
        int l  = 0;
        int maxl = 0;
        int maxfreq = 0;
        for(int r = 0; r<n; r++){
            char ch = s.charAt(r);
            map.put(ch  , map.getOrDefault(ch , 0)+1);
            maxfreq = Math.max(maxfreq , map.get(ch));
            while((r-l+1) - maxfreq > k ){
                map.put(s.charAt(l) , map.get(s.charAt(l))-1);
                l++;
            }
            maxl = Math.max(maxl , r-l+1);
        }
        return maxl;
    }
}