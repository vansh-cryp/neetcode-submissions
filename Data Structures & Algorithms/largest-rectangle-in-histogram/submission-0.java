class Solution {
    public int largestRectangleArea(int[] heights) {
        Stack<Integer> st = new Stack<>();

        int n = heights.length;
        int ans = Integer.MIN_VALUE;

        for (int i = 0; i < n; i++) {

            while (!st.isEmpty() && heights[st.peek()] >= heights[i]) {

                int height = heights[st.pop()];
                int pse = st.isEmpty() ? -1 : st.peek();
                int nse = i;

                int width = nse - pse - 1;

                ans = Math.max(ans, height * width);
            }

            st.push(i);
        }

        while (!st.isEmpty()) {

            int height = heights[st.pop()];   // Fixed here
            int pse = st.isEmpty() ? -1 : st.peek();
            int nse = n;

            int width = nse - pse - 1;

            ans = Math.max(ans, height * width);
        }

        return ans;
    }
}