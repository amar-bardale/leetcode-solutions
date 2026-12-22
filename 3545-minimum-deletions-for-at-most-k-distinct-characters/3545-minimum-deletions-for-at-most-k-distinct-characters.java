class Solution {
    public int minDeletion(String s, int k) {
        int n = s.length();
        int[] freq = new int[26];
        int diff = 0;
        for(int i = 0; i<n; i++){
            if(freq[s.charAt(i)-'a']==0){
                diff++;
            }
            freq[s.charAt(i)-'a']++;
        }
        int ans = 0;
        if(diff>k){
            Arrays.sort(freq);
            int i = 0;
            while(i<n && freq[i]==0){
                i++;
            }
            while((26-i)>k){
                ans+=freq[i];
                freq[i] = 0;
                i++;
            }
        }
        return ans;
    }
}