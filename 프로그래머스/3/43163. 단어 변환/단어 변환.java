import java.util.*;

class Solution {

    static int minCnt = 100;
    
    static boolean[] vis;
    
    static void dfs(String begin, String target, String[] words, int cnt) {
        
        if (begin.equals(target)) {
            minCnt = Math.min(minCnt, cnt);
            return;
        }
        
        // 순서대로 할필요는 없고 모든 경우의 수를 돌아야하는데...
        for (int i = 0; i < words.length; i++) {
            String s = words[i];
            
            if (!vis[i] && canChange(begin, s)) {
                vis[i] = true;
                System.out.print(s + "->");
                dfs(s, target, words, cnt + 1);
                vis[i] = false;
            }
        }
        
    }
    
    static boolean canChange(String word, String compare) {
        int cnt = 0;
        
        for (int i = 0; i < word.length(); i++) {
            if (word.charAt(i) != compare.charAt(i)) {
                cnt++;    
            }
        } 
        
        if (cnt == 1) return true;
        
        return false;
    }
    
    public int solution(String begin, String target, String[] words) {
        int answer = 0;
        vis = new boolean[words.length];
        
        System.out.print(begin + "->");
        dfs(begin, target, words, 0);
        
        
        if (minCnt == 100) {
            return 0;
        }
        
        return minCnt;
    }
    
    
}