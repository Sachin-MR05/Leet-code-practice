class Solution {
    public int findCenter(int[][] edges) {
        Map<Integer,Integer> map = new HashMap<>();

        for(int[] arr:edges){
            map.put(arr[1],map.getOrDefault(arr[1],0)+1);
        }
        int value = Integer.MIN_VALUE;
        int center = 0;
        for(Map.Entry<Integer,Integer> entry : map.entrySet()){
            if(value < entry.getValue()){
                center = entry.getKey();
                value = entry.getValue();
            }
        }
        return center;
    }
}