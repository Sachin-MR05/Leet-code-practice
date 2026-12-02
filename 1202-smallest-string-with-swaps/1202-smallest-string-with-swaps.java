class Solution {
    int[] parent ;
    public  int find(int i){
        if(parent[i]!=i) parent[i] = find(parent[i]);
        return parent[i];
    }
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
     parent = new int[s.length()];
     for(int i =0;i<s.length();i++) parent[i]=i;
        for(int i = 0;i< pairs.size();i++){
            int a = find(pairs.get(i).get(0));
            int b = find(pairs.get(i).get(1));

            if(a != b) parent[b] = a;
            
        }

        Map<Integer, PriorityQueue<Character>> group = new HashMap<>();

        for(int i = 0;i<s.length();i++){
            int root = find(i);
            group.putIfAbsent(root, new PriorityQueue<Character>());

            group.get(root).add(s.charAt(i));
        }

    
        StringBuilder result = new StringBuilder();
        for(int i = 0;i<s.length();i++){
        result.append(group.get(parent[i]).poll());
        }
        return result.toString();
    }

}