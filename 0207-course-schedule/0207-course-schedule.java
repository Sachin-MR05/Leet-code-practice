class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        int[] indegree = new int[numCourses];
        List<List<Integer>> dependency = new ArrayList<>();

        for(int i =0;i<numCourses;i++){
            dependency.add(new ArrayList<Integer>());
        }

        for(int[] arr: prerequisites){
            int course = arr[0];
            int requirement = arr[1];
            dependency.get(requirement).add(course);
            indegree[course]++;
        }

        Queue<Integer> q = new LinkedList<>();

        for(int i =0;i<numCourses;i++){
            if(indegree[i]==0) q.offer(i);
        }
        int count = 0;

        while(!q.isEmpty()){
            int course = q.poll();
            count++;

            for(int next:dependency.get(course)){
                indegree[next]--;
                if(indegree[next] == 0){
                    q.offer(next);
                }
            }
        }
        return count==numCourses;

    }
}