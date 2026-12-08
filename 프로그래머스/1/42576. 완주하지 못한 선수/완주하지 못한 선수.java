import java.util.*;

class Solution {
    public String solution(String[] participant, String[] completion) {
        String answer = "";
        
        Map<String, Integer> pm = new HashMap<>();
        for (int i = 0; i < participant.length; i++) {
            String p = participant[i];
            pm.put(p, pm.getOrDefault(p, 0) + 1);
        }
        
        for (int i = 0; i < completion.length; i++) {
            String c = completion[i];
            if (pm.containsKey(c)) {
                pm.put(c, pm.get(c) - 1);
                if (pm.get(c) == 0) pm.remove(c);
            }
        }
        
        for (String s : pm.keySet()) {
            answer = s;
        }
        
        return answer;
    }
}