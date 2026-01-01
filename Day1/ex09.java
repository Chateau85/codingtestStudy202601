package Day1;

import java.util.*;
public class ex09 {
    public static void main(String[] args) {
        int decimal1 = 10;
        int decimal2 = 27;
        int decimal3 = 12345;
        System.out.println(solution(decimal1));
        System.out.println(solution(decimal2));
        System.out.println(solution(decimal3));
    }
    public static String solution(int decimal){
        Stack<Integer> stack = new Stack<>();
        while (decimal > 0 ) {
            stack.push(decimal % 2);
            decimal /= 2;
        }
        StringBuilder sb = new StringBuilder();
        while (!stack.isEmpty()) {
            sb.append(stack.pop());
        }
        return sb.toString();
    }
}
