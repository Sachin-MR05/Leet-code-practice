
class Solution {

    public int[] maxNumber(int[] nums1, int[] nums2, int k) {
        int[] ans = new int[k];

        int start = Math.max(0,k-nums2.length);
        int end = Math.min(nums1.length, k);

        for(int x = start;x <=end ;x++){

            int[] arr1 = minStack(nums1,x);
            int[] arr2 = minStack(nums2,k-x);

            int[] merged = merge(arr1,arr2);

            if(greater(merged,0,ans,0)){
                ans = merged;
            }
        }
        return ans;
    }

    public int[] minStack(int[] arr,int num){
        int[] res = new int[num];

        int top=0;
        int remove = arr.length -num;

        for(int i =0; i<arr.length;i++){
            while(top >0 && remove > 0 && res[top-1]<arr[i]){
                top--;
                remove--;
            }

            if(top<num){
                res[top++] = arr[i];
            }
            else{
                remove--;
            }
        }
        return res;
    }

    public int[] merge(int[] arr1, int[] arr2){
        int[] res = new int[arr1.length+arr2.length];

        int i = 0;
        int j =0;

        int c =0;

        while(i<arr1.length || j<arr2.length){
            if(greater(arr1,i,arr2,j)){
                res[c++] = arr1[i];
                i++;
            }else{
                res[c++]= arr2[j];
                j++;
            }
        }
        return res;
    }

    public boolean greater(int[] arr1, int n1, int[] arr2, int n2){
        int l1 = arr1.length;
        int l2 = arr2.length;

        int i = n1;
        int j = n2;
        while(i<l1 && j<l2){
            if(arr1[i]!= arr2[j]) return arr1[i] > arr2[j];
            i++;
            j++;
        }
        return l1 -i > l2 -j;
    }
}
