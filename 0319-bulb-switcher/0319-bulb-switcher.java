class Solution {
    public int bulbSwitch(int n) {
        // int sum =0;
        // Set<Integer> set = new HashSet<>();
        // for(int i =2;i<=n;i++){
        //     while(sum+i <= n){
        //         sum+=i;
        //         if(set.contains(sum)) set.remove(sum);
        //         else set.add(sum);
        //     }
        //     sum =0;
        // }
        // return n-set.size();

        return (int)Math.sqrt(n);
    }
}