class Solution {
    public long maxProduct(int[] nums) {
        int l = nums.length;

        int[] abs = new int[l];

        for(int i =0;i<l;i++){
            abs[i] = Math.abs(nums[i]);
        }

        Arrays.sort(abs);

        return (long)abs[l-1] * abs[l-2] * 100000l;
    }
}