package Day1;
// 120817
import java.util.*;
public class pr01 {
    public static void main(String[] args) {
        int[] numbers1 = {1,2,3,4,5,6,7,8,9,10};
        int[] numbers2 = {89,90,91,92,93,94,95,96,97,98,99};
        System.out.println(solution(numbers1));
        System.out.println(solution(numbers2));
    }
    private static double solution(int[] numbers) {
        int sum = Arrays.stream(numbers).sum();
        return (double) sum / numbers.length;
    }
}
