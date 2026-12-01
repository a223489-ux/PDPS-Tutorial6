import java.util.Scanner;
import java.util.Stack;

public class BalanceSymbolChecker {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextLine()) {
            sc.close();
            return;
        }

        String line = sc.nextLine().trim();
        sc.close();

        if (!line.endsWith(";")) {
            System.out.println("ERROR: no END OF STRING in the expression");
            return;
        }

        Stack<Character> stack = new Stack<>();
        boolean balanced = true;

        for (int i = 0; i < line.length(); i++) {
            char ch = line.charAt(i);

            if (ch == '(' || ch == '[' || ch == '{') {
                stack.push(ch);
            } else if (ch == ')' || ch == ']' || ch == '}') {
                if (stack.isEmpty()) {
                    balanced = false;
                    break;
                }
                char top = stack.pop();
                if ((ch == ')' && top != '(') ||
                    (ch == ']' && top != '[') ||
                    (ch == '}' && top != '{')) {
                    balanced = false;
                    break;
                }
            }
        }

        if (balanced && stack.isEmpty()) {
            System.out.println("Balance");
        } else {
            System.out.println("Unbalance");
        }
    }
}
