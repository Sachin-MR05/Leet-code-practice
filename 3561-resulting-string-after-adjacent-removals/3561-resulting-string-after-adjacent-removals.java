class Solution {
    public String resultingString(String s) {

        Stack<Character> st = new Stack<>();

        for(int i = 0;i<s.length();i++){
            char ch = s.charAt(i);
            if(!st.isEmpty() && isConsicutive(ch,st.peek())){
                st.pop();
            }
            else st.push(ch);
        }
        StringBuilder sb  = new StringBuilder();
        while(!st.isEmpty())
        sb.append(st.pop());

        return sb.reverse().toString();
    }
    boolean isConsicutive(char a, char b){
        int diff = Math.abs(a-b);
        return diff == 1 || diff == 25;
    }
}