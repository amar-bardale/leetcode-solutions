class Solution {
    public int findMaxLength(int[] nums) {
        int n = nums.length;
        Map<Integer, Integer> mp = new HashMap<>();
        int pre = 0;
        int ans = 0;
        mp.put(0, -1);
        for(int i = 0; i<n; i++){
            if(nums[i]==1) pre+=1;
            else pre-=1;
            if(mp.containsKey(pre)){
                int len = i-mp.get(pre);
                ans = Math.max(ans, len);
            }
            else{
                mp.put(pre, i);
            }
        }
        return ans;
    }
}