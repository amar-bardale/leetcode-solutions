class Solution {
    public int lengthOfLongestSubstring(String s) {
        int n = s.length();
        Set<Character> st = new HashSet<>();
        int i = 0;
        int j = 0;
        int ans = 0;
        while(i<=j && j<n){
            if(st.contains(s.charAt(j))){
                st.remove(s.charAt(i));
                i++;
            }
            else{
                ans = Math.max(ans, j-i+1);
                st.add(s.charAt(j));
                j++;
            }
        }
        return ans;
    }
}