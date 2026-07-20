class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> st = new Stack<>();
        for(String c : tokens){
            if(c.equals("+")){
                st.push(st.pop() + st.pop());
            }else if(c.equals("-")){
                int a = st.pop();
                st.push(st.pop()- a);
            }else if(c.equals("*")){
                st.push(st.pop() * st.pop());
            }else if(c.equals("/")){
                int a = st.pop();
                st.push(st.pop() / a);
            }else{
                st.push(Integer.parseInt(c));
            }
        }
        return st.pop();
    }
}
