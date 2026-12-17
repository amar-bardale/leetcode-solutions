class Solution {
    public int numSubarraysWithSum(int[] nums, int goal) {
        Map<Integer, Integer> mp = new HashMap<>();

        int n = nums.length;
        int pre = 0;
        mp.put(0, 1);
        int ans = 0;
        for(int i = 0; i<n; i++){
            pre+=nums[i];
            if(mp.containsKey(pre-goal)){
                ans+=mp.get(pre-goal);
            }
            mp.put(pre, mp.getOrDefault(pre, 0)+1);
        }
        return ans;
    }
}