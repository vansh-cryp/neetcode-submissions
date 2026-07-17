public class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> numSet = new HashSet<>();
        for(int num : nums){
            numSet.add(num);
        }
        int ans = 0;
        for(int num : nums){
            if(!numSet.contains(num-1)){
                int temp = 1;
                while(numSet.contains(num+temp)){
                    temp++;
                }
                ans = Math.max(temp,ans);
            }
        }
        return ans;
    }
}
