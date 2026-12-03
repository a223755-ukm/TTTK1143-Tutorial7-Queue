import java.util.ArrayDeque;
import java.util.Deque;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class StackAndQueue {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in, "UTF-8");
        int t = Integer.parseInt(sc.nextLine().trim());

        for (int i = 0; i < t; i++) {
            String line = sc.nextLine();
            Deque<Character> stack = new ArrayDeque<>(); // push/pop work at the top
            Queue<Character> queue = new LinkedList<>();

            for (char c : line.toCharArray()) {
                if (Character.isLetter(c)) {
                    stack.push(c);
                } else if (c == '*') {
                    if (!stack.isEmpty()) {
                        queue.add(stack.pop());
                    }
                }
            }

            StringBuilder sb = new StringBuilder();
            sb.append("[ ");
            for (char c : stack) {          // iterates from the top of the stack
                sb.append(c).append(" ");
            }
            sb.append("] [ ");
            for (char c : queue) {          // iterates from the front of the queue
                sb.append(c).append(" ");
            }
            sb.append("]");
            System.out.println(sb);
        }
    }
}