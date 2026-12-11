class Solution {
    public int minimumDeletions(String s) {
        int bCount = 0;
        int dp = 0;

        for(int i = 0; i < s.length(); i++) {
            if(s.charAt(i) == 'b') {
                bCount++;
            } else {
                dp = Math.min(dp + 1, bCount);
            }
        }

        return dp;
    }
}