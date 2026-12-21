import java.util.*;

public class JL_2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        
        Stack<Character> stack = new Stack<>();
        
        for (int i = 0; i < s.length(); i++) {
            char current = s.charAt(i);
            
            if (!stack.isEmpty() && stack.peek() == current) {
                stack.pop();
            } else {
                stack.push(current);
            }
        }
        
        String result = "";
        while (!stack.isEmpty()) {
            result = stack.pop() + result;
        }
        
        System.out.println(result);
        sc.close();
    }
}
