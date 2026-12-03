class Solution {
    public int findPages(int[] arr, int k) {
        // code here
        long high = 0;
        long low = 0;
        
        if(arr.length < k) return -1;
        for(int i =0;i<arr.length;i++){
            high+=arr[i];
            low = Math.max(arr[i],low);
        }
        long ans = low;
        while(low <= high){
            long mid = low +(high - low)/2;
            if(canAllocate(arr,k,mid)){
                high = mid-1;
                ans = mid;
            }
            else{
                low = mid+1;
            }
        }
        return (int)ans;
    }
    public boolean canAllocate(int[] arr,int k,long limit){
        int page = 0;
        int stud = 1;
        
        for(int i =0;i<arr.length;i++){
            if(page+ arr[i] <= limit){
                page+=arr[i];
            }else{
                stud++;
                page = arr[i];
            }
        }
        return stud <= k;
    }
}