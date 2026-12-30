class Solution {
    public String kthDistinct(String[] arr, int k) {
        String result = "";

        Map<String,Integer> map = new HashMap<>();

        for(String ch : arr){
            map.put(ch,map.getOrDefault(ch,0)+1);
        }
        for(String s : arr){

            int freq = map.get(s);

            if(freq == 1) k--;
            if(k==0){
                result = s;
                break;
            }
        }
        return result;
    }
}