import java.util.Scanner;
import java.util.Stack;

public class PostfixMachine {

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

        String expr = line.substring(0, line.length() - 1).trim();
        if (expr.isEmpty()) {
            return;
        }

        String[] tokens = expr.split("\\s+");
        Stack<Integer> stack = new Stack<>();

        for (String token : tokens) {
            if (token.matches("\\d+")) {
                stack.push(Integer.parseInt(token));
            } else {
                int operand2 = stack.pop();
                int operand1 = stack.pop();
                switch (token) {
                    case "+":
                        stack.push(operand1 + operand2);
                        break;
                    case "-":
                        stack.push(operand1 - operand2);
                        break;
                    case "*":
                        stack.push(operand1 * operand2);
                        break;
                    case "/":
                        stack.push(operand1 / operand2);
                        break;
                    default:
                        throw new IllegalArgumentException("Unsupported operator: " + token);
                }
            }
        }

        System.out.println(stack.pop());
    }
}
