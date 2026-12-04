class Solution {
    public String removeDuplicates(String s) {
        Stack<Character> st = new Stack<>();

        for(int i = 0;i<s.length();i++){
            char ch = s.charAt(i);
            if(!st.isEmpty() && st.peek() == ch){
                st.pop();
            }
            else{
                st.push(ch);
            }
        }
            char[] result = new char[st.size()];
            while(!st.isEmpty()){
                result[st.size()-1]= st.pop();
            }
            return new String(result);
    }
}