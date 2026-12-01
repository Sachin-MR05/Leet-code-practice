class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        // int count =0;
        // long hour = Integer.MAX_VALUE;

        // while(hour > h){
        //    hour = 0;
        //    count++;
        //    for(int i = 0;i<piles.length;i++){
        //         hour+= (long)Math.ceil((double)piles[i]/count);
        //    }
        // }
        // return count;

        int low = 1;
        int high = 0;

        for(int p: piles){
            high = Math.max(p, high);
        }
        int ans = high;

        while(low<=high){
            int mid = low + (high - low)/2;

            if(canEat(piles,h,mid)){
                ans = mid;
                high = mid-1;
                if (ans == h) return ans;
            }
            else low = mid +1;
        }
        return ans;
        
    }

    static boolean canEat(int[] piles,int h,int k){
        long hour = 0;
        for(int p: piles){
            hour+=((long)p+k-1)/k;
        }
        return hour<=h;
    }
}   