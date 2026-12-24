class Solution {
    public int maxArea(int[] heights) {
        int i=0,max=0;
        int n = heights.length -1;
        while(i<n){
            int w =n-i;
            int h = Math.min(heights[i],heights[n]);
            max=Math.max(max,h*w);
            if(heights[i]<heights[n])
            i++;
            else
            n--;
        }
        return max;
    }
}
