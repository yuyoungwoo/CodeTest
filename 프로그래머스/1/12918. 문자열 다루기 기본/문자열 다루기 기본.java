class Solution {
    public boolean solution(String s) {
        boolean answer = true;
        
        int len = s.length();
        
        if (len == 4 || len == 6) {
            for(int i = 0; i < len; i++) {
                char c = s.charAt(i);
                if (c < '0' || c > '9') {
                    answer = false;
                    return answer;
                }
            }
            return answer;
        } else {
            answer = false;
            return answer;
        }
        
        
    }
}