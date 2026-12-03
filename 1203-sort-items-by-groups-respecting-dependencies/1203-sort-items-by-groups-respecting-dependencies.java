class Solution {
    public List<Integer> topoSort(int V , List<List<Integer>> adj , int[]indegree){
        Queue<Integer> q = new LinkedList<>();
        List<Integer> topo = new ArrayList<>();

        for(int i=0 ; i<V ; i++){
            if(indegree[i]==0){
                q.add(i);
            }
        }

        while(!q.isEmpty()){
            int node = q.poll();
            topo.add(node);

            for(int neigh  : adj.get(node)){
                indegree[neigh]--;
                if(indegree[neigh]==0){
                    q.add(neigh);
                }
            }
        }

        return topo;


    }
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        for(int i=0 ; i< n ; i++){
            if(group[i]==-1){
                group[i] = m++;
            }
        }

        List<List<Integer>> itemGraph = new ArrayList<>();

        for(int i=0 ; i<n ; i++){
            itemGraph.add(new ArrayList<>());
        }


        List<List<Integer>> groupGraph = new ArrayList<>();

        for(int i=0 ; i<m ; i++){
            groupGraph.add(new ArrayList<>());
        }


        int [] itemIndegree = new int[n];
        int [] groupIndegree = new int[m];

        for(int i=0 ; i<n ; i++){

            for(int prev : beforeItems.get(i)){
                itemGraph.get(prev).add(i);
                itemIndegree[i]++;

                if(group[prev] != group[i]){
                    groupGraph.get(group[prev]).add(group[i]);
                    groupIndegree[group[i]]++;
                }
            }
        }

        List<Integer> itemOrder = topoSort(n , itemGraph , itemIndegree);
        List<Integer> groupOrder = topoSort(m , groupGraph , groupIndegree);

        if(itemOrder.size()!=n || groupOrder.size()!=m){
            return new int[0];
        }

        List<List<Integer>> groupedItems = new ArrayList<>();

        for(int i=0 ; i<m ; i++){
            groupedItems.add(new ArrayList<>());
        }

        for(int items : itemOrder){
            groupedItems.get(group[items]).add(items);
        }

        int []ans = new int[n];
        int idx=0;

        for(int g : groupOrder){
            for(int item : groupedItems.get(g)){
                ans[idx++] = item; 
            }
        }

        return ans;
    }
}