class Solution {
    public int minDays(int[] bloomDay, int m, int k) {
        int high = 0;
        int low = Integer.MAX_VALUE;

        long required = (long)m*(long)k;

        if(bloomDay.length < required) return -1;

        for(int i =0 ;i<bloomDay.length;i++){
            high = Math.max(high, bloomDay[i]);
            low = Math.min(low, bloomDay[i]);
        }
        while(low<=high){
            int mid = low+(high - low)/2;

            if(canMake(bloomDay,m,k,mid)){
                high = mid-1;
            }
            else low = mid +1;
        }
        return low;
    }
    public boolean canMake(int[] bloomDay,int m,int k,int day){
        int count_f = 0;
        int count_b = 0;
        int previous = 0;
        for(int i =0;i<bloomDay.length;i++){//iterating each day
            if(bloomDay[i] <= day){
                    count_f++;
            
                if(count_f==k){
                    count_b++;
                    count_f=  0;   
                }
            }
            else count_f = 0;
        }
        return count_b >=m;
    }
}