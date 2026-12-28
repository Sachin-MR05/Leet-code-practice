class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        List<List<Integer>>  dependency= new ArrayList<>();

        int[] indegree = new int[numCourses];

        for(int i =0;i<numCourses;i++){
            dependency.add(new ArrayList<>());
        }

        for(int[] arr: prerequisites){
            int course = arr[0];
            int depend = arr[1];

            dependency.get(depend).add(course);
            indegree[course]++;
        }

        Queue<Integer> q = new LinkedList<>();
        for(int i =0;i<dependency.size();i++){
            if(indegree[i]==0) q.offer(i);
        }

        List<Integer> order = new ArrayList<>();
        while(!q.isEmpty()){
            int node = q.poll();
            order.add(node);

            for(int n : dependency.get(node)){
                indegree[n]--;
                if(indegree[n]==0)q.offer(n);
            }
        }
        if(order.size()!=numCourses) return new int[0];
        int[] result = new int[order.size()];
        for(int i = 0;i<order.size();i++){
            result[i] = order.get(i);
        }
        return result;
    }
}