import java.util.*;

class Solution {
    
    static List<List<Integer>> adj;
    static boolean[] vis;
    
    static void bfs(int x) {
        Queue<Integer> q = new ArrayDeque<>();
        vis[x] = true;
        q.offer(x);
        
        while (!q.isEmpty()) {
            int now = q.poll();
            for (int a : adj.get(now)) {
                if (!vis[a]) {
                    vis[a] = true;
                    q.offer(a);
                }
            }
        }
    }
  
    
    public int solution(int n, int[][] computers) {
        int answer = 0;
        
        adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        
        for (int i = 0; i < n; i++) {
            for (int j = 0 ; j < n; j++) {
                
                if (i == j) continue;
                
                if (computers[i][j] == 1) {
                    adj.get(i).add(j);
                }
            }
        }
        
        for (int i = 0; i < n; i++) {
            System.out.println(i + " : " + adj.get(i));
        }   
        
        vis = new boolean[n];
        
        for (int i = 0; i < n; i++) {
            if (!vis[i]) {
                bfs(i);
                answer++;
            }
        }
        
        return answer;
    }
}