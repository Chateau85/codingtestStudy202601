package Day1;
import java.util.Arrays;
import java.util.Collections;
import java.util.TreeSet;
public class ex02 {
    public static void main(String[] args) {
        int[] input1 = {4,2,2,1,3,4};
        int[] input2 = {2,1,1,3,2,5,4};
        System.out.println(Arrays.toString(solution(input1)));
        System.out.println(Arrays.toString(solution(input2)));
    }
    /* Stream으로 해결
    private static int[] solution(int[] input){
        // 중복값 제거
        Integer[] result = Arrays.stream(input).boxed().distinct().toArray(Integer[]::new);
        Arrays.sort(result, Collections.reverseOrder());
        // int형 배열로 변경 후 반환
        return Arrays.stream(result).mapToInt(Integer::intValue).toArray();
    }
    */
    // TreeSet으로 해결
    private static int[] solution(int[] input){
        // 중복값 제거, 내림차순 정렬
        TreeSet<Integer> treeSet = new TreeSet<>(Collections.reverseOrder());
        for (int num : input) {
            treeSet.add(num);
        }
        // int형 배열에 담아서 반환
        int[] result = new int[treeSet.size()];
        for (int i = 0; i < result.length; i++) {
            result[i] = treeSet.pollFirst();
        }
        return result;
    }
}
