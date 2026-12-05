import java.util.Stack;
import java.util.Scanner;

public class Problem01QueueUsingTwoStacks {
    private Stack<Integer> input = new Stack<>();
    private Stack<Integer> output = new Stack<>();

    public void enqueue(int value) {
        input.push(value);
    }

    public int dequeue() {
        if (isEmpty()) {
            throw new IllegalStateException("Queue is empty");
        }
        moveIfNeeded();
        return output.pop();
    }

    public int peek() {
        if (isEmpty()) {
            throw new IllegalStateException("Queue is empty");
        }
        moveIfNeeded();
        return output.peek();
    }

    private void moveIfNeeded() {
        if (output.isEmpty()) {
            while (!input.isEmpty()) {
                output.push(input.pop());
            }
        }
    }

    public boolean isEmpty() {
        return input.isEmpty() && output.isEmpty();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Problem01QueueUsingTwoStacks queue = new Problem01QueueUsingTwoStacks();

        System.out.print("How many elements do you want to enqueue? ");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            System.out.print("Enter value: ");
            queue.enqueue(sc.nextInt());
        }

        System.out.println("Dequeued elements:");
        while (!queue.isEmpty()) {
            System.out.println(queue.dequeue());
        }
        sc.close();
    }
}
