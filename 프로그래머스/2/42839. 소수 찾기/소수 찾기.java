import java.util.*;

class Solution {
    
    static char[] arr;
    static boolean[] vis;
    static Set<Integer> set;
    
    static void dfs(String k) {
        
        if (!k.isEmpty()) {
            set.add(Integer.parseInt(k));
        }
       
        for (int i = 0; i < arr.length; i++) {
            if (!vis[i]) {
                vis[i] = true; 
                dfs(k + String.valueOf(arr[i]));
                vis[i] = false;
            }    
        }
    }
    
    public int solution(String numbers) {
        int answer = 0;
        arr = numbers.toCharArray();
        vis = new boolean[arr.length];
        set = new HashSet<>();
        
        dfs("");
        
        for (int s : set) {
            if (isPrime(s)) {
                answer++;
            }
        }
        
        return answer;
    }
    
    static boolean isPrime(int number) {
        int cnt = 0;
        for (int i = 1; i <= number; i++) {
            if (number % i == 0) cnt++;
        }
        
        if (cnt == 2) return true;
        return false;
    }
}