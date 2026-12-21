import java.util.*;

class DisjointSet {
    public int[] size, parent;

    DisjointSet(int n) {
        size = new int[n + 1];
        parent = new int[n + 1];

        for (int i = 0; i <= n; i++) {
            parent[i] = i;
            size[i] = 1;
        }
    }

    int findUPar(int node) {
        if (parent[node] == node) {
            return node;
        }

        return parent[node] = findUPar(parent[node]);
    }

    void unionBySize(int u, int v) {
        int ulp_u = findUPar(u);
        int ulp_v = findUPar(v);

        if (ulp_u == ulp_v) {
            return;
        }

        if (size[ulp_u] < size[ulp_v]) {
            parent[ulp_u] = ulp_v;
            size[ulp_v] += size[ulp_u];
        }
        else {
            parent[ulp_v] = ulp_u;
            size[ulp_u] += size[ulp_v];
        }
    }
}

class Solution {

    public boolean isValid(int i, int j, int n) {
        if (i >= 0 && i < n && j >= 0 && j < n) {
            return true;
        }

        return false;
    }

    public int largestIsland(int[][] grid) {
        int n = grid.length;
        DisjointSet ds = new DisjointSet(n * n);

        int[] dr = {-1, 0, 1, 0};
        int[] dc = {0, 1, 0, -1};

        
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {

                if (grid[i][j] == 0) {
                    continue;
                }

                for (int k = 0; k < 4; k++) {
                    int newr = i + dr[k];
                    int newc = j + dc[k];

                    if (isValid(newr, newc, n) && grid[newr][newc] == 1) {

                        int nodeNo = i * n + j;
                        int adjNodeNo = newr * n + newc;

                        ds.unionBySize(nodeNo, adjNodeNo);
                    }
                }
            }
        }

        int mx = 0;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {

                if (grid[i][j] == 1) {
                    continue;
                }

                HashSet<Integer> components = new HashSet<>();

              
                for (int k = 0; k < 4; k++) {
                    int newr = i + dr[k];
                    int newc = j + dc[k];

                    if (isValid(newr, newc, n) && grid[newr][newc] == 1) {
                        components.add(ds.findUPar(newr * n + newc));
                    }
                }

             
                int sumTotal = 0;

                for (Integer parent : components) {
                    sumTotal += ds.size[parent];
                }


                mx = Math.max(mx, sumTotal + 1);
            }
        }

        for (int cellNo = 0; cellNo < n * n; cellNo++) {
            mx = Math.max(mx, ds.size[ds.findUPar(cellNo)]);
        }

        return mx;
    }
}