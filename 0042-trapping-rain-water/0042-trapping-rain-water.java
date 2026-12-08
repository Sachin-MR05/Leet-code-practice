class Solution {
     public int trap(int[] height) {
    //     int water =0;
    //     int L_wall = 0;
    //     int R_wall = 0;
    //     int left = 0;
    //     int right = height.length-1;


    //     while(left<right){

    //         if(height[left] < height[right]){
    //         if(height[left] >= L_wall) {
    //         L_wall = height[left];
    //         }
    //         else {
    //         water += L_wall - height[left];
    //         }
    //         left++;
    //         }

    //         else{
    //         if(height[right] >= R_wall) {
    //         R_wall = height[right];
    //         }

    //         else {
    //         water += R_wall - height[right];
    //         }
    //         right--;
    //         }

    //     }
    //     return water;

    int l_max = 0;
    int water = 0;

    for(int i = 0;i<height.length-1;i++){

        if(height[i]>=l_max){
            l_max = height[i];
            continue;
        }

        int r_max = 0;
        int min_w  = 0;
        for(int j =i+1;j<height.length;j++){
            if(height[j]>height[i] && height[j] > r_max){
                r_max = height[j];
                min_w = Math.min(r_max,l_max);
            }
        }
        water+= (min_w > height[i]) ? min_w - height[i] : 0;
    }
    return water;
    }
}