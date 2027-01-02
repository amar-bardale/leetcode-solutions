class Solution {
    public int secondHighest(String s) {
        int n = s.length();
        int ans = -1;
        int max = -1;
        for(int i = 0; i<n; i++){
            int ch = s.charAt(i)-'0';
            if((ch)>=10) continue;
            else{
                if(ch>max){
                    ans = max;
                    max = ch;
                }
                else if(ch<max && ch>ans){
                    ans = ch;
                }
            }
        }
        return ans;
    }
}