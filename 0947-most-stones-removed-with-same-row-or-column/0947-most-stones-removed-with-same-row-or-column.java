class DisjointSet{
    int [] rank;
    int [] parent;

    DisjointSet(int n){
        rank = new int[n+1];
        parent = new int[n+1];

        for(int i=0 ; i<=n ; i++){
            parent[i] = i;
        }
    }

    int findUPar(int node){
        if(parent[node]==node){
            return node;
        }
        return parent[node] = findUPar(parent[node]);
    }

    void unionByRank(int u , int v){
        int ulp_u = findUPar(u);
        int ulp_v = findUPar(v);

        if(ulp_u == ulp_v){
            return;
        }

        if(rank[ulp_u] > rank[ulp_v]){
            parent[ulp_v] = ulp_u;
        }
        else if(rank[ulp_u]<rank[ulp_v]){
            parent[ulp_u] = ulp_v;
        }
        else{
            parent[ulp_v] = ulp_u;
            rank[ulp_u]++;
        }

    }

}

class Solution {
    public int removeStones(int[][] stones) {
        int maxRow = 0;
        int maxCol = 0;
        for(int i=0 ; i<stones.length ; i++){
            maxRow = Math.max(maxRow , stones[i][0]);
            maxCol = Math.max(maxCol , stones[i][1]);
        }
        DisjointSet ds = new DisjointSet(maxRow + maxCol + 1);
        HashMap<Integer , Integer> mpp = new HashMap<>();

        for(int i=0 ; i<stones.length ; i++){
            int nodeRow = stones[i][0];
            int nodeCol = stones[i][1] + maxRow + 1;
            ds.unionByRank(nodeRow , nodeCol);
            mpp.put(nodeRow , 1);
            mpp.put(nodeCol , 1);
        }

        int cnt  = 0;
        for(Map.Entry<Integer , Integer> entry : mpp.entrySet()){
            if(ds.findUPar(entry.getKey()) == entry.getKey()){
                cnt++;
            }
        }
        return stones.length - cnt;
        
    }
}