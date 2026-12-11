class Solution {
    public List<List<Integer>> allPathsSourceTarget(int[][] graph) {

        List<List<Integer>> paths = new ArrayList<>();
        List<Integer> path = new ArrayList<>();

        dfs(0,paths,path,graph);

        return paths;
    }
    public void dfs(int Node,List<List<Integer>> paths,List<Integer> path, int[][] graph){
        path.add(Node);

        if(Node == graph.length-1){
            paths.add(path);
            return;
        }
        if(graph[Node].length==0) return;

        for(int N : graph[Node]){
            dfs(N,paths,new ArrayList<>(path),graph);
        }
    }
}