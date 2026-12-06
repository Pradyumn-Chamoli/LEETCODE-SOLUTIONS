class Solution {
    public int[][] validArrangement(int[][] pairs) {
        Map<Integer , List<Integer>> adj = new HashMap<>();
        Map<Integer , Integer> indegree = new HashMap<>();
        Map<Integer , Integer> outdegree = new HashMap<>();

        for(int []edge : pairs){
            int u = edge[0];
            int v = edge[1];

            if(!adj.containsKey(u)){
                adj.put(u , new ArrayList<>());
            }

            adj.get(u).add(v);

            indegree.put(v , indegree.getOrDefault(v,0)+1);
            outdegree.put(u , outdegree.getOrDefault(u,0)+1);

        }

        int startNode = pairs[0][0];

        for(int node : adj.keySet()){
            if(outdegree.getOrDefault(node,0)-indegree.getOrDefault(node,0)==1){
                startNode = node;
                break;
            }
        }

        Stack<Integer> st = new Stack<>();
        st.push(startNode);

        List<Integer> eulerPath = new ArrayList<>();

        while(!st.isEmpty()){
            int curr =st.peek();

            if(adj.containsKey(curr) && !adj.get(curr).isEmpty()){
                List<Integer> neighbour = adj.get(curr);

                int neigh = neighbour.remove(neighbour.size()-1);

                st.push(neigh);
            }
            else{
                eulerPath.add(curr);
                st.pop();
            }

        }

        Collections.reverse(eulerPath);

        int [][] result = new int[pairs.length][2];

        for(int i=0 ; i<eulerPath.size()-1 ; i++){
            result[i][0] = eulerPath.get(i);
            result[i][1] = eulerPath.get(i+1);
        }

        return result;

        
    }
}