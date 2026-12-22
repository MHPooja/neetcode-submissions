class Solution {
    public int[] twoSum(int[] nums, int target) {
        int l=0;
        int n = nums.length -1;
       while(l<n){
             int s=nums[l]+nums[n];
             if(s==target)
                 return new int[]{l + 1, n + 1};
            else if( s < target)
            l++;
            else n--;
             }   
                    return new int[]{-1,-1};
    }
}
