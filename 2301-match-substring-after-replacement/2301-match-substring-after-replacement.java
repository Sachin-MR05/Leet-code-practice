class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        Map<Character,Set<Character>> map = new HashMap<>();

        for(char[] arr : mappings){
            map.computeIfAbsent(arr[0],k ->new HashSet<Character>()).add(arr[1]);   
        }
        int n = sub.length();
        int m = s.length() - (n -1);
        for(int i =0;i<m;i++){
            int count = 0;
            Set<Character> check = new HashSet<>(); 
            for(int j =0;j<n;j++){
                char main = s.charAt(i+j);
                char subs = sub.charAt(j);
                if(main !=subs){
                    if(map.containsKey(subs)){
                        if(map.get(subs).contains(main)){
                        } 
                        else break;
                    }
                    else break;
                }
                count++;
            }
            if(count==n) return true;
        }
        return false;
    }
}