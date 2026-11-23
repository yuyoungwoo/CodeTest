class Solution {
    public int solution(int n, int w, int num) {
        int answer = 0;

        // 여기에 풀이 작성

        int rows = (n + w -1) / w;   // n을 w로 나눈 몫을 올림한 값 = 필요한 층 수;
        int[][] box = new int[rows][w];

        int number = 1; // 지금 놓을 상자 번호
        for(int i = rows - 1; i >= 0; i--) {     // 열 쌓고
            int floor = rows - 1 - i;              // 실제 층 번호 (0층 = 맨 아래)
            for(int j = 0; j < w; j++) {    // 행 올리고
                if(number > n)  break;      // 상자 다 놓으면 멈추기
                if (floor % 2 == 0) {
                    box[i][j] = number;           // 짝수 층: 왼쪽부터
                } else {
                    box[i][w - 1 - j] = number;   // 홀수 층: 오른쪽부터
                }
                number++;
            }
        }

        // 확인용 출력
        for(int i = 0; i < rows; i++) {
            System.out.println(java.util.Arrays.toString(box[i]));
        }

        // num 위치 찾기
        int row = 0;
        int col = 0;
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < w; j++) {
                if (box[i][j] == num) {
                    row = i;
                    col = j;
                }
            }
        }

        // 확인용 출력
        System.out.println("num " + num + " 위치 → 행: " + row + ", 열: " + col
                + " (" + (rows - row) + "층, 왼쪽에서 " + (col + 1) + "번째 칸)");

        // num이 있는 행부터 맨 위까지, 같은 열에서 0이 아닌 상자 세기
        for (int i = row; i >= 0; i--) {
            if (box[i][col] != 0) {
                answer++;
            }
        }
        return answer;
    }
}