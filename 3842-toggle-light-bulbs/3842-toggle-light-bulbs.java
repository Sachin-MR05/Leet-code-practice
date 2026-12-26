class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {

        Set<Integer> set = new HashSet<>();
        for(int n :bulbs){
            if(set.contains(n)) set.remove(n);
            else{
                set.add(n);
            }
        }
        List<Integer> list = new ArrayList<>(set);
        Collections.sort(list);
        return list;
    }
}