class Solution {
    public List<Integer> partitionLabels(String s) {
        // int mark = 0;
        // List<Integer> list = new ArrayList<>();
        // int start = 0;
        // for(int i =0;i<s.length();i++){
        //     for(int j = i;j<s.length();j++){
        //         if(s.charAt(i)==s.charAt(j) && j > mark){
        //             mark = j;
        //         }
        //     }
        //     if(mark == s.length()-1){
                
        //         list.add(mark+1 - start);
        //         return list;
        //     } 
        //     if(mark == i) {
        //         list.add(mark+1-start);
        //         start = mark+1;
        //         }
        // }


        int[] boundry = new int[26];
        for(int i =0;i<s.length();i++){
            boundry[s.charAt(i)-'a'] = i;
        }
        List<Integer> result = new ArrayList<>();
        int end = 0;
        int start = 0;
        for(int i =0;i<s.length();i++){
            end = Math.max(end,boundry[s.charAt(i)-'a']);

            if(i == end){
                result.add(end - start +1);
                start = end + 1;
            }
        }
        return result;
    }
}