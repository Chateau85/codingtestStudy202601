package Day1;
// 120821
import java.util.*;
public class pr02 {
    public static void main(String[] args) {
        int[] num_list1 = {1,2,3,4,5};
        int[] num_list2 = {1,1,1,1,1,2};
        int[] num_list3 = {1,0,1,1,1,3,5};
        System.out.println(Arrays.toString(solution(num_list1)));
        System.out.println(Arrays.toString(solution(num_list2)));
        System.out.println(Arrays.toString(solution(num_list3)));
    }
    public static int[] solution(int[] num_list) {
        int left = 0, right = num_list.length - 1;
        while (left < right) {
            int temp = num_list[left];
            num_list[left] = num_list[right];
            num_list[right] = temp;
            left++;
            right--;
        }
        return num_list;
    }
}
