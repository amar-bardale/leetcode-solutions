class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int[] prePro = new int[n];
        int[] sufPro = new int[n];
        int pre = 1;
        int suf = 1;
        for(int i = 1; i<n; i++){
            pre = pre*nums[i-1];
            prePro[i] = pre;
            suf = suf*nums[n-i];
            sufPro[n-i-1] = suf;
        }
        prePro[0] = 1;
        sufPro[n-1] = 1;
        int[] ans = new int[n];
        for(int i = 0; i<n; i++){
            ans[i] = prePro[i]*sufPro[i];
        }
        return ans;
    }
}