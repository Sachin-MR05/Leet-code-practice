class Solution {
    public int maxScore(int[] cardPoints, int k) {
        int max = 0;
        int left_sum = 0;
        int right_sum = 0;

        for(int i =0;i<k;i++){
            left_sum += cardPoints[i];
        }
        max = left_sum;
        int n = cardPoints.length -1;
        for(int i = k -1;i >=0;i--){
            
            left_sum -= cardPoints[i];
            right_sum += cardPoints[n];

            n--;

            max = Math.max(max,left_sum+right_sum);
        }

        return max;
    }
}