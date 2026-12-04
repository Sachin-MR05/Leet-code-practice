class MinStack {
    Stack<Long> st ;
    long min;
    public MinStack() {
        st = new Stack<>();
        min = 0;
    }
    
    public void push(int value) {
        if(st.isEmpty()){
            min = value;
            st.push((long)value);
        }
        else{
            if(value < min){
                st.push(2L*value - min);
                min = value;
            }
            else{
                st.push((long)value);
            }
        }
    }
    
    public void pop() {
        if(st.isEmpty()){
            return;
        }
        else{
            long top = st.pop();
            if(top < min){
                min = 2*min - top;
            }
        }   
    }
    
    public int top() {
        if(st.isEmpty()) return -1;
        else{
            if(st.peek()< min) return (int) min;
            else{
                long top = st.peek();
                return (int)top;
            } 
        }
    }
    
    public int getMin() {
        if(st.isEmpty()) return -1;
        return (int)min;
    }
}

/**
 * Your MinStack object will be instantiated and called as such:
 * MinStack obj = new MinStack();
 * obj.push(value);
 * obj.pop();
 * int param_3 = obj.top();
 * int param_4 = obj.getMin();
 */