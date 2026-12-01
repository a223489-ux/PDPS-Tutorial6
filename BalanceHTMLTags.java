import java.util.Scanner;
import java.util.Stack;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class BalanceHTMLTags {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextLine()) {
            sc.close();
            return;
        }

        String html = sc.nextLine();
        sc.close();

        Stack<String> stack = new Stack<>();
        Pattern pattern = Pattern.compile("(?i)</?[pbiu]>");
        Matcher matcher = pattern.matcher(html);
        boolean balanced = true;

        while (matcher.find()) {
            String tag = matcher.group().toLowerCase();
            if (!tag.startsWith("</")) {
                stack.push(tag.substring(1, tag.length() - 1));
            } else {
                String closeName = tag.substring(2, tag.length() - 1);
                if (stack.isEmpty() || !stack.pop().equals(closeName)) {
                    balanced = false;
                    break;
                }
            }
        }

        if (balanced && stack.isEmpty()) {
            System.out.println("Balance");
        } else {
            System.out.println("Not balance");
        }
    }
}
