class Solution {
    static class Pair{
        char ch;
        int count;
        Pair(char ch,int count){
            this.ch = ch;
            this.count = count;
        }
    }
    public String removeDuplicates(String s, int k) {
    //     int t = k;
    //     boolean clear = false;
    //     Stack<Character> st = new Stack<>();
        
    //     while(s.length()>k && !clear){
    //         st.clear();
    //         clear = true;
    //         int count = 1;
    //         for(int i =0;i<s.length();i++){
    //             char ch = s.charAt(i);
    //             if(!st.isEmpty()&&st.peek()==ch){
    //                 count++;
    //                 st.push(ch);
    //             }
    //             else{
    //                 count =1;
    //                 st.push(ch);
    //             }
    //             if(count == k){
    //                 while(count-->0){
    //                     st.pop();
                        
    //                 }
    //                 clear = false;
    //             }
    //         }
    //         s="";
    //         for(char ch:st){
    //             s+=ch;
    //         }
    //     }
    //     return s;
    Stack<Pair> st = new Stack<>();
    for(int i =0;i<s.length();i++){
        char ch = s.charAt(i);
        if(!st.isEmpty() && st.peek().ch==ch){
            st.peek().count++;
            if(st.peek().count >= k) st.pop();
        }
        else{
            st.push(new Pair(ch,1));
        }
    }
    StringBuilder sb = new StringBuilder();
    while(!st.isEmpty()){
        Pair p = st.pop();
        for(int i =0;i<p.count;i++){
            sb.append(p.ch);
        }
    }
    return sb.reverse().toString();
    }
}