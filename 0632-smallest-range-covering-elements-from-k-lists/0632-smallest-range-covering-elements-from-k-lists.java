class Solution {
    public int[] smallestRange(List<List<Integer>> nums) {
        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;
        int min_range = Integer.MAX_VALUE;
        int ri = 0;
        int rj =0;

        int k = nums.size();

        PriorityQueue<int[]> pq = new PriorityQueue<>((a,b)-> a[2]-b[2]);

        for(int i =0;i<k;i++){
            int val = nums.get(i).get(0);
            max = Math.max(max,val);

            pq.offer(new int[]{i,0,val});
        }

        while(pq.size()==k){
            int[] arr = pq.poll();

            int i = arr[0];
            int j = arr[1];
            int val = arr[2];

            if(min_range > max - val){
                min_range = max-val;
                ri = val;
                rj = max;
            }
            if(j+1 < nums.get(i).size()){
                int n_val = nums.get(i).get(j+1);
                pq.offer(new int[]{i,j+1,n_val});
                max = Math.max(max,n_val);
            }
        }
        return new int[]{ri,rj};
    }
}