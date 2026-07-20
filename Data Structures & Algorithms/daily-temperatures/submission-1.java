public class Solution {
    public int[] dailyTemperatures(int[] temp) {
        int n = temp.length;
        int[] res = new int[temp.length];
        Stack<Integer> st = new Stack<>();
        for(int i = n-1; i >= 0;i--){
            while(!st.isEmpty() && temp[i] >= temp[st.peek()]){
                st.pop();
            }
            res[i] = st.isEmpty() ? 0 : st.peek();
            st.push(i);
        }

        for(int i = 0; i < n;i++){
            if(res[i] == 0){
                continue;
            }else{
                res[i] = res[i] - i;
            }
        }
        return res;
    }
}