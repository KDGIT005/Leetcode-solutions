class Solution {
    public int maxScore(int[] cardPoints, int k) {
        int n = cardPoints.length;
        int lsum = 0;
        int rsum  = 0;
        int ans = 0;
        for(int i = 0; i<k; i++){
            lsum  += cardPoints[i];
        }
        ans = lsum;
        int idx  = n-1;
        for(int i = k-1; i>= 0; i--){
            lsum -= cardPoints[i];
            rsum += cardPoints[idx];
            idx--;
            ans = Math.max(ans , lsum + rsum); 
        }
        return ans;
    }
}