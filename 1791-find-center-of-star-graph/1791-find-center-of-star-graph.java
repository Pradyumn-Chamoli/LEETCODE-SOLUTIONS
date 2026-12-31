class Solution {
    public int findCenter(int[][] edges) {
        List<List<Integer>> adj = new ArrayList<>();

        for(int i=0 ; i<=edges.length+2 ; i++){
            adj.add(new ArrayList<>());
        }

        for(int i=0 ; i<edges.length ; i++){
            int u = edges[i][0];
            int v = edges[i][1];
            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        int []indegree = new int[edges.length+2];
        for(int i=0 ; i<adj.size() ; i++){
            for(Integer it : adj.get(i)){
                indegree[it]++;
            }
        }

        int maxIn = 0;
        int maxIdx = 0;

        for(int i=1 ; i<indegree.length ; i++){
            if(indegree[i]>maxIn){
                maxIn = indegree[i];
                maxIdx = i;
            }
        }

        return maxIdx;


        
    }
}