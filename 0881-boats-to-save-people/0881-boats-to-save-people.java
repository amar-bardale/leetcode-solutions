class Solution {
    public int numRescueBoats(int[] people, int limit) {
        int n = people.length;
        int i = 0, j = n-1;
        int ans = 0;
        Arrays.sort(people);
        while(i<=j){
            if((people[i]+people[j])<=limit){
                ans++;
                i++;
                j--;
            }
            else{
                j--;
                ans++;
            }
        }
        return ans;
    }
}