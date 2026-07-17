class Solution {
    public int maxArea(int[] heights) {
        int start = 0;
        int end = heights.length-1;
        int ans = 0;
        while(start < end){
            ans = Math.max((end-start)*Math.min(heights[start],heights[end]),ans);
            if(heights[start] > heights[end]){
                end--;
            }else{
                start++;
            }

        }
        return ans;
    }
}
