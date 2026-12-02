class Solution {
    public int shipWithinDays(int[] weights, int days) {
        // int cap = 0;
        // for(int weight : weights) cap = Math.max(cap, weight);
        // cap-=1;
        // int d = Integer.MAX_VALUE;
        // while(d > days){
        //     int load = 0;
        //     cap++;
        //     d=1;
        //     for(int weight : weights){
        //         load+= weight;
        //         if(load > cap){
        //             load = weight;
        //             d++;
        //         }
        //     }
        // }
        // return cap;

        int low = 0;
        int high = 0;

        for(int weight: weights){
            low = Math.max(low,weight);
            high += weight;
        }

        while(low < high){
            int mid = low + (high - low) / 2;

            if(canShip(weights,days,mid))
                 high = mid;
            
            else low = mid +1;
        }

        return low;

    }
    private boolean canShip(int[] weights, int days , int cap){
        int load = 0;
        int d =1;
        for(int weight: weights){
            load += weight;
            if(load > cap) {
                load = weight;
                d++;
            }
        }
        return d<=days;
    }
}