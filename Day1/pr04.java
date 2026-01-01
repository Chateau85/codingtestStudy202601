package Day1;
// 12910
import java.util.*;
public class pr04 {
    public static void main(String[] args) {
        int[] arr1 = {5,9,7,10}; int divisor1 = 5;
        int[] arr2 = {2,36,1,3}; int divisor2 = 1;
        int[] arr3 = {3,2,6}; int divisor3 = 10;
        System.out.println(Arrays.toString(solution(arr1, divisor1)));
        System.out.println(Arrays.toString(solution(arr2, divisor2)));
        System.out.println(Arrays.toString(solution(arr3, divisor3)));
    }
    public static int[] solution(int[] arr, int divisor) {
        TreeSet<Integer> treeSet = new TreeSet<>();
        for (int num : arr) {
            if (num % divisor == 0) {
                treeSet.add(num);
            }
        }
        int[] answer = treeSet.stream().mapToInt(Integer::intValue).toArray();
        if (answer.length == 0) {
            return new int[]{-1};
        }
        return answer;
    }
}
