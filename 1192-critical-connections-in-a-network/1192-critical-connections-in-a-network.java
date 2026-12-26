class Solution {
    private int timer = 1;

    private void dfs(int node , int parent , int [] vis , int [] tin , int [] low , List<List<Integer>> border , List<List<Integer>> adj){
        vis[node] = 1;
        tin[node] = low[node] = timer;
        timer++;
        for(Integer it : adj.get(node)){
            if(it==parent){
                continue;
            }
            if(vis[it]==0){
                dfs(it , node , vis , tin , low , border , adj);
                low[node] = Math.min(low[it] , low[node]);

                if(low[it] > tin[node]){
                    border.add(new ArrayList<>(Arrays.asList(it , node)));
                }

            }
            else{
                low[node] = Math.min(low[node] , tin[it]);

            }
        }


    }


    public List<List<Integer>> criticalConnections(int n, List<List<Integer>> connections) {
        List<List<Integer>> adj = new ArrayList<>();
        for(int i=0 ; i<n ; i++){
            adj.add(new ArrayList<>());
        }

        for(List<Integer> it : connections){
            int u = it.get(0);
            int v = it.get(1);
            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        int[]vis = new int[n];
        int[]tin = new int[n];
        int[]low = new int[n];

        List<List<Integer>> border = new ArrayList<>();
        for(int i=0 ; i<n ; i++){
            if(vis[i]==0){
                 dfs(i , -1 , vis , tin , low , border , adj);
            }
        }
        return border;
    }
}

