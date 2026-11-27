import java.util.Arrays;

class Solution {
    public String solution(String s) {
        char[] arr = s.toCharArray();   // 1. 문자열 → char 배열
        Arrays.sort(arr);               // 2. 오름차순 정렬 (대문자가 앞으로 감)

        // 3. 뒤집어서 내림차순으로
        return new StringBuilder(new String(arr)).reverse().toString();
    }
}