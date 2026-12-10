class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {

        Map<Integer,Integer> map = new HashMap<>();

        for(int i =0;i<nums.length;i++){
            map.put(nums[i],i);
        }
        
        for(int[] arr : operations){
            int old = arr[0];
            int newr = arr[1];
            int index = map.get(old);
            nums[index] = newr;
            map.remove(old);
            map.put(newr,index);

        }
        return nums;
    }
}