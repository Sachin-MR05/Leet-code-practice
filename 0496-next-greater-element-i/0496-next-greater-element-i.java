class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
    int[] result = new int[nums1.length]; 
    for(int i = 0;i < nums1.length ; i++){
        int curr = -1;
        int ans = -1;
        for(int j = 0 ;j< nums2.length;j++){
            if (nums1[i] == nums2[j]) curr = nums1[i];
            if (curr != -1 && nums2[j] > nums1[i]){
                ans = nums2[j];
                break;
            }
        }
            result[i]= ans;
    }
    return result;
    }
}


