class Solution {
    
    static int maxStg = -1;
    
    static void dfs(int k, int stg, int[][] dungeons, boolean[] vis) {
                
        for (int i = 0; i < dungeons.length; i++) {
            if (!vis[i] && dungeons[i][0] <= k) {
                vis[i] = true;
                dfs(k - dungeons[i][1], stg + 1, dungeons, vis);
                vis[i] = false;
            }
        }
        
        maxStg = Math.max(maxStg, stg);
    }
    
    public int solution(int k, int[][] dungeons) {
        
        boolean[] vis = new boolean[dungeons.length];
        
        dfs (k, 0, dungeons, vis);
        
        return maxStg;
    }
}