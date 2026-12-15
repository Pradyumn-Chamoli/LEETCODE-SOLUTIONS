class Solution {
    public int[][] findFarmland(int[][] land) {
        int m = land.length;
        int n = land[0].length;

        List<int[]> ans = new ArrayList<>();
        boolean[][] vis = new boolean[m][n];

        int[] dr = {-1, 0, 1, 0};
        int[] dc = {0, 1, 0, -1};

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {

                if (land[i][j] == 1 && !vis[i][j]) {

                    int r1 = i, c1 = j;
                    int r2 = i, c2 = j;

                    Queue<int[]> q = new LinkedList<>();
                    q.offer(new int[]{i, j});
                    vis[i][j] = true;

                    while (!q.isEmpty()) {
                        int[] cell = q.poll();

                        int r = cell[0];
                        int c = cell[1];

                        r2 = Math.max(r2, r);
                        c2 = Math.max(c2, c);

                        for (int k = 0; k < 4; k++) {
                            int nr = r + dr[k];
                            int nc = c + dc[k];

                            if (nr >= 0 && nr < m &&
                                nc >= 0 && nc < n &&
                                land[nr][nc] == 1 &&
                                !vis[nr][nc]) {

                                vis[nr][nc] = true;
                                q.offer(new int[]{nr, nc});
                            }
                        }
                    }

                    ans.add(new int[]{r1, c1, r2, c2});
                }
            }
        }

        return ans.toArray(new int[ans.size()][]);
    }
}