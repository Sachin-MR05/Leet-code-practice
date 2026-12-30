class Solution {
    public List<String> findAllRecipes(String[] recipes, List<List<String>> ingredients, String[] supplies) {
        
        HashMap<String,List<Integer>> map = new HashMap<>();
        int[] indgree = new int[recipes.length];

        for(int i =0;i<ingredients.size();i++){
            for(String ingredient: ingredients.get(i)){
                map.computeIfAbsent(ingredient,(k) -> new ArrayList<Integer>()).add(i);
                indgree[i]++;
            }
        }

        Queue<String> q = new ArrayDeque<>();

        for(String supplie:supplies){
            q.add(supplie);
        }

        List<String> result = new ArrayList<>();
        while(!q.isEmpty()){
            String ingredient = q.poll();
            List<Integer> list = map.get(ingredient);
            if (list == null) continue;
            for(int recipe: map.get(ingredient)){
            indgree[recipe]--;
            if(indgree[recipe] ==0){
                 q.add(recipes[recipe]);
                 result.add(recipes[recipe]);
            }
            }
        }
        return result;
    }
}