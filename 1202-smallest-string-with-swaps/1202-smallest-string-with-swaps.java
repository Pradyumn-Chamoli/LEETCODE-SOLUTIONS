class Solution {
    int [] parent;
    int [] rank;

    public int find(int x){
        if(parent[x]==x){
            return x;
        }

        return parent[x] = find(parent[x]);
    }

    public void union(int x , int y){
        int xParent = find(x);
        int yParent = find(y);

        if(xParent == yParent){
            return;
        }

        if(rank[xParent]>rank[yParent]){
            parent[yParent] =  xParent;
        }
        else if(rank[yParent] > rank[xParent]){
            parent[xParent] = yParent;
        }
        else{
            parent[yParent] = xParent;
            rank[xParent]++;
        }
    }
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();

        parent = new int[n];
        rank = new int[n];

        for(int i=0 ; i<n ; i++){
            parent[i] = i;
        }

        for(List<Integer> p : pairs){
            union(p.get(0) , p.get(1));
        }

        HashMap<Integer , List<Integer>> mpp = new HashMap<>();

        for(int i=0 ; i<n ; i++){
            int root = find(i);

            if(!mpp.containsKey(root)){
                mpp.put(root , new ArrayList<>());
            }

            mpp.get(root).add(i);
        }

        char [] result = s.toCharArray();

        for(List<Integer> indices : mpp.values()){
            List<Character> chars = new ArrayList<>();

            for(int idx : indices){
                chars.add(s.charAt(idx));
            }

            Collections.sort(chars);

            for(int k=0 ; k<indices.size() ; k++){
                int idx = indices.get(k);
                result[idx] =  chars.get(k);
            }
        }

        return new String(result);

        
    }
}