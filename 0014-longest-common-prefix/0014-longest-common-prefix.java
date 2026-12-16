class Solution {
    public String longestCommonPrefix(String[] strs) {
        int n = strs.length;
        Arrays.sort(strs);
        String l = strs[0];
        String r = strs[n-1];
        int idx = 0;
        for(int i = 0; i<l.length(); i++){
            if(l.charAt(i) == r.charAt(i)){
                idx++;
            }else{
                break;
            }
        }
        return l.substring(0,idx);
    }
}