package Day1;
// 12909
import java.util.*;
public class ex08 {
    public static void main(String[] args) {
        String s1 = "()()";
        String s2 = "(())()";
        String s3 = ")()(";
        String s4 = "(()(";
        System.out.println(solution(s1));
        System.out.println(solution(s2));
        System.out.println(solution(s3));
        System.out.println(solution(s4));
    }
    public static boolean solution(String s) {
        Stack<Character> stack = new Stack<>();
        for (char ch : s.toCharArray()) {
            if (ch == '(') {
                stack.push(ch);
            } else {
                if(stack.isEmpty()) {
                    return false;
                } else{
                    stack.pop();
                }
            }
        }
        return stack.isEmpty();
    }
}
