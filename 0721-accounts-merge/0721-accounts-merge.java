class DisjointSet{

    int []rank , parent;

    DisjointSet(int n){
        rank = new int[n+1];
        parent = new int[n+1];
        for(int i=0 ; i<n ; i++){
            parent[i] = i;
        }
    }

    int findUPar(int node){
        if(node == parent[node]){
            return node;
        }
        return parent[node] = findUPar(parent[node]);
    }

    void unionByRank(int u , int v){
        int ulp_u = findUPar(u);
        int ulp_v = findUPar(v);

        if(rank[ulp_u]<rank[ulp_v]){
            parent[ulp_u] = ulp_v;
        }
        else if(rank[ulp_u]>rank[ulp_v]){
            parent[ulp_v] = ulp_u;
        }
        else{
            parent[ulp_v] = ulp_u;
            rank[ulp_u]++;
        }
    }
}



class Solution {
    static List<List<String>> accountsMerge(List<List<String>> accounts) {

        int n = accounts.size();

        DisjointSet ds = new DisjointSet(n);

        Map<String , Integer> mapMailNode = new HashMap<>();

        for(int i=0 ; i<n ; i++){
            for(int j=1  ; j<accounts.get(i).size() ; j++){
                String mail  = accounts.get(i).get(j);

                if(!mapMailNode.containsKey(mail)){
                    mapMailNode.put(mail , i);
                }

                else{
                    ds.unionByRank(i , mapMailNode.get(mail));
                }
            }
        }

        List<List<String>> mergedMails = new ArrayList<>();

        for(int i=0 ; i<n ; i++){
            mergedMails.add(new ArrayList<>());
        }

        for(Map.Entry<String , Integer> entry : mapMailNode.entrySet()){
            String mail = entry.getKey();
            int node = ds.findUPar(entry.getValue());

            mergedMails.get(node).add(mail);
        }

        List<List<String>> ans = new ArrayList<>();

        for(int i=0 ; i<n ; i++){

            if(mergedMails.get(i).isEmpty()){
                continue;
            }

            Collections.sort(mergedMails.get(i));
            List<String> temp = new ArrayList<>();
            temp.add(accounts.get(i).get(0));
            temp.addAll(mergedMails.get(i));
            ans.add(temp);
        }

        ans.sort(Comparator.comparing(list->list.get(0)));
        return ans;
       
    }
}
     