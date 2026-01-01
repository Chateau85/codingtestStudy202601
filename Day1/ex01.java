package Day1;

import java.util.Arrays;
public class ex01 {
    public static void main(String[] args) {
        int[] input1 = {1,-5,2,4,3};
        int[] input2 = {2,1,1,3,2,5,4};
        int[] input3 = {6,1,7};
        System.out.println(Arrays.toString(solution(input1)));
        System.out.println(Arrays.toString(solution(input2)));
        System.out.println(Arrays.toString(solution(input3)));
    }
    public static int[] solution(int[] input){
        Arrays.sort(input);
        return input;
    }
}
