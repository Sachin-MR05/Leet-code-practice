class Solution {
    public int minLights(int[] lights) {
        // int n = lights.length;
        // boolean visiblity[] = new boolean[n];
        // for(int i =0;i<n;i++){
        //     if(lights[i]>0){
        //         int left = Math.max(0,i-lights[i]);
        //         int right = Math.min(n-1,i+lights[i]);

        //         for(int j = left; j <=right;j++){
        //             visiblity[j] = true;
        //         }
        //     }
        // }

        // int count = 0;
        // int i =0;
        // while(i<n){
        //     if(visiblity[i]){
        //         i++;
        //         continue;
        //     }
        //     int pos = Math.min(n-1,i+1);
        //     count++;
        //     i = pos+2;
        // }
        // return count;


        int n = lights.length;
        int range[] = new int[n+1];
        for(int i =0;i<n;i++){
            if(lights[i]>0){
                int left = Math.max(0,i-lights[i]);
                int right = Math.min(n-1,i+lights[i]);

                range[left]++;
                range[right+1]--;
            }
        }

        int count = 0;
        int i =0;
        int active = 0;
        while(i<n){
            active += range[i];
            if(active > 0){
                i++;
                continue;
            }
            count++;
            for (int j = i + 1; j < Math.min(n, i + 3); j++) {
                active += range[j];
            }
            i +=3;
            
        }
        return count;
    }
}