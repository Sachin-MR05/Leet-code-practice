class Solution {
    class Cont{
        char p;
        int index;
        Cont(char p,int index){
            this.p = p;
            this.index = index;
        }
    }
    public int longestValidParentheses(String s) {
        char[] arr = s.toCharArray();
        int valid = 0;
        int max = 0;
        int L_val = 0;
        Stack<Cont> st = new Stack<>();
        st.push(new Cont(')',-1));
        for(int i = 0;i<arr.length;i++){
            if(arr[i]=='('){
                st.push(new Cont('(',i));
            }
            else{
                st.pop();
                if(st.isEmpty()){
                    st.push(new Cont(')',i));
                }
                else{
                    max = Math.max(max,i-st.peek().index);
                }
            }
        }
        return max;
    }
}