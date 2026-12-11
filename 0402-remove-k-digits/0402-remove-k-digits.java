class Solution {
    public String removeKdigits(String num, int k) {

        if(num.length() == k) return "0";
        Stack<Character> st = new Stack<>();
        StringBuilder sb = new StringBuilder();
        for(int i = 0;i<num.length();i++){
            char c = num.charAt(i);
            while(!st.isEmpty() && st.peek()>c && k-->0){
                st.pop();
            }
            st.push(c);
        }
        while(k-->0) st.pop();
        int size = st.size();
        for(int i =0;i<size;i++){
            sb.append(""+st.pop());
        }
        while(sb.length() -1 > 0 && (sb.charAt(sb.length()-1)=='0')){
            sb.deleteCharAt(sb.length()-1);
        }
        return sb.reverse().toString();
    }
}