class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer>st=new Stack<>();
        for(String token : tokens){
            switch(token){
                case "+"->{
                    int r=st.pop();
                    int l=st.pop();
                    st.push(l+r);
                }
                case "-"->{
                    int r=st.pop();
                    int l=st.pop();
                    st.push(l-r);
                }
                case "*"->{
                    int r=st.pop();
                    int l=st.pop();
                    st.push(l*r);
                }
                case "/"->{
                    int r=st.pop();
                    int l=st.pop();
                    st.push(l/r);
                }
                default -> {
                    st.push(Integer.parseInt(token));
                }
            }
        }
        return st.pop();
        
    }
}