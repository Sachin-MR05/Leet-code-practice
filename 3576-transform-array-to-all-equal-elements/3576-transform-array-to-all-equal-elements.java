class Solution {
    public boolean canMakeEqual(int[] nums, int k) {
        int n = nums.length;
        int pOpp = 0;
        int nOpp = 0;

        int[] copy = nums.clone();
        for(int i =0;i<n;i++){
            if(nums[i]==1) continue;

            else if(i+1 <n){
                nums[i]*=-1;
                nums[i+1]*=-1;
                pOpp++;
            }
            else pOpp = k+1;
        }
        nums = copy;
        for(int i =0;i<n;i++){
            if(nums[i]==-1) continue;

            else if(i+1 <n){
                nums[i]*=-1;
                nums[i+1]*=-1;
                nOpp++;
            }
            else nOpp = k+ 1;
        }

        if(pOpp<=k || nOpp <=k) return true;
        return false;
    }
}