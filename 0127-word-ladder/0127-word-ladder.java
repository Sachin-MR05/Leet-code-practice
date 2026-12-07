class Solution {
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        Set<String> set = new HashSet<>(wordList);

        if(!set.contains(endWord))return 0;

        Deque<String> q = new ArrayDeque<>();

        q.offer(beginWord);

        int level = 1;
        while(!q.isEmpty()){
            int size = q.size();
            for(int l = 0;l<size;l++){
            String word = q.poll();
            char[] arr = word.toCharArray();
            for(int i =0;i<word.length();i++){
                char original = arr[i];
                for(char j='a';j<='z';j++){
                    arr[i]= j;
                    String newString = new String(arr);
                    
                    if (newString.equals(endWord)) return level+1;
                    if(set.contains(newString)){
                        q.offer(newString);
                        set.remove(newString);
                    }
                }
                arr[i]= original;
            }
            }
            level++;
        }
        return 0;
    } 
}