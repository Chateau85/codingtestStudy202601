package Day1;
// 68644
import java.util.Arrays;
import java.util.TreeSet;
public class ex03 {
    public static void main(String[] args) {
        int[] numbers1 = {2,1,3,4,1};
        int[] numbers2 = {5,0,2,7};
        System.out.println(Arrays.toString(solution(numbers1)));
        System.out.println(Arrays.toString(solution(numbers2)));
    }

    private static int[] solution(int[] numbers) {
        TreeSet<Integer> treeSet = new TreeSet<>();
        // 두 수를 선택하는 모든 경우의 수를 반복문으로 구함
        for (int i = 0; i < numbers.length; i++){
            for (int j = i + 1; j < numbers.length; j++){
                treeSet.add(numbers[i] + numbers[j]);
            }
        }
        // int형 배열로 변환하여 반환
        int[] answer = new int[treeSet.size()];
        for (int i = 0; i < answer.length; i++){
            answer[i] = treeSet.pollFirst();
        }
        return answer;
    }
}
