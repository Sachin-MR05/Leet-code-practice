class Solution {
    public int maxDistance(int[] position, int m) {

        Arrays.sort(position);
        long low = 1;
        long high = position[position.length -1] - position[0];

        long ans = 0;
        while(low <= high){
            long mid = low+(high - low)/2;

            if(canPlace(position,m,mid)) {
                ans = mid;
                low = mid+1;
            }
            else {
                high = mid-1;
                }
        }
        return (int)ans;
    }
    public boolean canPlace(int[] position,int m,long mid){
        long last_placed = position[0];
        int count = 1;

        for(int i =1;i<position.length;i++){
            if(position[i]-last_placed >= mid){
                count++;
                last_placed = position[i];
            }
        }
        return count >= m;
    }
}