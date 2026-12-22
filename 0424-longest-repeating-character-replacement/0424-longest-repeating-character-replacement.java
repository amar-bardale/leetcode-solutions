class Solution {
    public int characterReplacement(String s, int k) {
        int n = s.length();
        int maxFreq = 0;
        int[] freq = new int[26];
        int left = 0;
        int ans = 0;
        for(int i = 0; i<n; i++){
            int f = ++freq[s.charAt(i)-'A'];
            maxFreq = Math.max(maxFreq, f);

            while((i-left+1 - maxFreq)>k){
                freq[s.charAt(left)-'A']--;
                left++;
            }
            ans = Math.max(i-left+1, ans);
        }
        return ans;
    }
}