package Day1;
// 87390
import java.util.*;
public class pr03 {
    public static void main(String[] args) {
        int n1 = 3, left1 = 2, right1 = 5;
        int n2 = 4, left2 = 7, right2 = 14;
        System.out.println(Arrays.toString(solution(n1, left1, right1)));
        System.out.println(Arrays.toString(solution(n2, left2, right2)));
    }
    public static int[] solution(int n, long left, long right) {
        // 결과 배열의 크기는 (right - left + 1)
        int len = (int)(right - left + 1);
        int[] answer = new int[len];

        // left부터 right까지 반복
        int index = 0;
        for (long i = left; i <= right; i++) {
            // n*n 배열을 한 줄로 펼쳤을 때, 인덱스 k는 원본 배열의 몇 행(row), 몇 열(col)에 해당할까?
            long row = i / n; // 몱
            long col = i % n; // 나머지
            // 행과 열 중 큰 값 + 1 이 해당 위치의 값
            answer[index++] = (int)(Math.max(row, col) + 1);
        }
        return answer;
    }
}
