class Solution {
    public int largestRectangleArea(int[] heights) {
        int area = 0;
        int n = heights.length;
        Stack<Integer> st = new Stack<>();
        for(int i = 0;i<=n;i++){
            int h = (i==n) ? 0:heights[i];
            while(!st.isEmpty() && h <= heights[st.peek()]){
                int height = heights[st.pop()];
                int width = (st.isEmpty()) ? i: i - st.peek() -1;

                area = Math.max(area , height* width);
            }
            st.push(i);
        }
        return area;
    }
}