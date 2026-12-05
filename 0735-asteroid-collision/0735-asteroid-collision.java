class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        Stack<Integer> st = new Stack<>();
        for(int i = 0;i<asteroids.length;i++){
            int re = asteroids[i];
            while(!st.isEmpty() && isColide(st.peek(),re)){
                re = result(st.pop(),re);
            }
            if(re != 0) st.push(re);
        }
        int[] arr = new int[st.size()];
        for(int i = st.size()-1 ; i>=0 ;i--){
            arr[i] = st.pop();
        }
        return arr;
    }
    boolean isColide(int a, int b){
        if(b<0 && a>0)
        return true;
        return false;
    }
    int result(int a,int b){
        int ca = Math.abs(a);
        int cb = Math.abs(b);

        if(ca>cb) return a;
        if(ca<cb) return b;

        return 0;
    }
}