/******************************************************************************

                            Online Java Compiler.
                Code, Compile, Run and Debug java program online.
Write your code in this editor and press "Run" button to execute it.

*******************************************************************************/
import java.util.*;

public class Main
{
    
    static int N, M;
    static int[] arr;
    static StringBuilder sb;
    static boolean[] vis;
    static int[] answer;
    
    private static void dfs(int k, int start) {
        
        if (k == M) {
            for (int i = 0; i < M; i++) {
                sb.append(arr[i] + " ");
            }
            
            sb.append("\n");
            return;
        }
        
        for (int i = start; i < N; i++) {
            if (!vis[i]) {
                vis[i] = true;
                arr[k] = answer[i];
                dfs(k+1, i+1);
                vis[i] = false;
            } 
 
        }
    }
    
	public static void main(String[] args) {
	    Scanner scanner = new Scanner(System.in);
	    sb = new StringBuilder();
        
	    N = scanner.nextInt();
	    M = scanner.nextInt();
	    
	    arr = new int[M];
	    answer = new int[N];
	    for (int i = 0; i < N; i++) {
	        answer[i] = scanner.nextInt();
	    }
	    
	    Arrays.sort(answer);
	    
	    vis = new boolean[N];
	    dfs(0, 0);
        
        System.out.println(sb);
	}
}