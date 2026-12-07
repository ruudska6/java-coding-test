import java.util.*;

class Solution {
    
    static int[] dx = {-1 , 1, 0, 0};
    static int[] dy = {0, 0, -1, 1};
    
    static boolean[][] vis;
    
    static int n, m;
    
    static void bfs(int x, int y, int[][] maps) {
        Queue<int[]> q = new ArrayDeque<>();
        q.offer(new int[] {x, y});
        vis[x][y] = true;
        
        while (!q.isEmpty()) {
            int[] now = q.poll();
            for (int i = 0; i < 4; i++) {
                int nx = now[0] + dx[i];
                int ny = now[1] + dy[i];
                
                if (nx >= 0 && nx < n && ny >= 0 && ny < m) {
                    if (!vis[nx][ny] && maps[nx][ny] == 1) {
                        q.offer(new int[] {nx, ny});
                        vis[nx][ny] = true;
                        maps[nx][ny] = maps[now[0]][now[1]] + 1;
                    }
                }
            }
        }
    } 
    
    public int solution(int[][] maps) {
        int answer = 0;
        n = maps.length;
        m = maps[0].length;
        
        vis = new boolean[n][m];
        
        bfs (0, 0, maps);
        
        for (int i = 0 ; i < n; i++) {
            System.out.println(Arrays.toString(maps[i]));
        }
        
        if (maps[n-1][m-1] > 1) {
            return maps[n-1][m-1];
        } else {
            return -1;
        }
        

    }
}