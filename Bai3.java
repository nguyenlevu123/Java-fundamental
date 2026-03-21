import java.util.Scanner;
import java.util.Stack;

public class Bai3 {
    public static boolean kiemtra(String s) {
        Stack<Character> stack = new Stack<>();

        // vong lap kiem tra bieu thuc
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == '(' || c == '[' || c == '{') {
                stack.push(c);

            }
            if (c == ')' || c == ']' || c == '}') {
                if (stack.isEmpty()) {
                    return false;
                }
                // kiem cac ngoac
                char top = stack.pop();
                if (c == ')' && top != '(') return false;
                if (c == ']' && top != '[') return false;
                if (c == '}' && top != '{') return false;

            }
        }

        return stack.isEmpty();

    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
            System.out.println("nhap bieu thuc: ");
              String input =sc.nextLine();

              if (input.trim().isEmpty()){
            System.out.println("loi");
            return;
        }

        boolean result =kiemtra(input);
        System.out.println(result);
    }
}
