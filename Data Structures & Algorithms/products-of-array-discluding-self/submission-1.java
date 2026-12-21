class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int[] ans = new int[n];

        for (int i = 0, p = 1; i < n; i++) {
            ans[i] = p;
            p *= nums[i];
        }
        for (int i = n - 1, p = 1; i >= 0; i--) {
            ans[i] *= p;
            p *= nums[i];
        }
        return ans;
    }
}  
