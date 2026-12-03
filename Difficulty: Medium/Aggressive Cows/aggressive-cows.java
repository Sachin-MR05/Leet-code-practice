class Solution {
    public int aggressiveCows(int[] arr, int k) {
        // code here
        Arrays.sort(arr);
        int high = arr[arr.length -1] - arr[0];
        int min = 0;

        int distance = 0;
        int current = 0;
        
        while(current <= high){
            int cow = 1;
            int last_placed =0;
            for(int i = 1;i<arr.length;i++){
                if(Math.abs(arr[last_placed]-arr[i]) >= current){
                    cow++;
                    last_placed = i;
                }
                    
            }
                
                if(cow >= k) {
                    distance = current;
     
                }else return distance;
            current++;
            
        }
        return distance;
    }
}