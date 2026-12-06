class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        int n = numCourses;
        int visited [] = new int[n];
        Arrays.fill(visited, -1);
        ArrayList<ArrayList<Integer>> arr = new ArrayList<>();
        for(int i =0; i< n;i++){
            arr.add((new ArrayList<>()));
        }
        int indegree [] = new int[n];
        for (int i = 0; i < prerequisites.length; i++) {
            int u = prerequisites[i][0];  
            int v = prerequisites[i][1]; 
            arr.get(v).add(u);
            indegree[u]++;
        }
        Queue<Integer> q = new LinkedList<>();
        for(int i = 0; i< n;i++){
            if(indegree[i] == 0){
                q.add(i);
            }
        }
        int idx = 0;
        while(!q.isEmpty()){
            int node = q.poll();
            visited[idx++] = node;
            for(int qu : arr.get(node)){
                indegree[qu]--;
                if(indegree[qu] == 0){
                    q.add(qu);
                }
            }
        }

        if(idx != n){
            return new int[0];
        }
        return visited;
    }
}
