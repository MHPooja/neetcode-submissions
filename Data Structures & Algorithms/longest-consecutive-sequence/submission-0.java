class Solution {
    public int longestConsecutive(int[] nums) {
        int n = nums.length;
        if (n == 0) return 0; 

        HashSet<Integer> set = new HashSet<>(); 
        for (int i = 0; i < n; i++)
            set.add(nums[i]);

        int[] arr = new int[set.size()];
        int j = 0;
        for (int num : set)
            arr[j++] = num;

        Arrays.sort(arr); 

        int max = 1, count = 1; 
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] == arr[i - 1] + 1) {
                count++;
            } else {
                if (count > max)
                    max = count;
                count = 1; 
            }
        }
        if (count > max) 
            max = count;

        return max;
    }
}
