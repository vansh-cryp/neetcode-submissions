class Solution {
    public int findMin(int[] nums) {
        int min = 1001;
        for(int i : nums){
            min = Math.min(i,min);
        }
        return min;
    }
}
