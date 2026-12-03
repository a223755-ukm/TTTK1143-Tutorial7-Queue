import java.util.ArrayDeque;
import java.util.Deque;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class PalindromePhrase {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in, "UTF-8");
        int t = Integer.parseInt(sc.nextLine().trim());

        for (int i = 0; i < t; i++) {
            String line = sc.nextLine();
            Deque<Character> stack = new ArrayDeque<>();
            Queue<Character> queue = new LinkedList<>();

            for (char c : line.toCharArray()) {
                if (Character.isLetterOrDigit(c)) {
                    char lower = Character.toLowerCase(c);
                    stack.push(lower);
                    queue.add(lower);
                }
            }

            boolean palindrome = true;
            while (!stack.isEmpty()) {
                char fromStack = stack.pop();
                char fromQueue = queue.remove();
                if (fromStack != fromQueue) {
                    palindrome = false;
                    break;
                }
            }

            System.out.println(palindrome ? "Yes" : "No");
        }
    }
}