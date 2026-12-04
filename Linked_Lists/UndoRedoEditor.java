import java.util.Scanner;

// Q8: Doubly Linked List - Undo/Redo for Text Editor
public class UndoRedoEditor {

    static class Node {
        String text;
        Node prev, next;

        Node(String text) {
            this.text = text;
        }
    }

    static final int MAX_STATES = 10;
    static Node head, tail, current;
    static int size = 1;
    static Scanner sc = new Scanner(System.in);

    static int readInt(String msg) {
        System.out.print(msg);
        return Integer.parseInt(sc.nextLine().trim());
    }

    static String readStr(String msg) {
        System.out.print(msg);
        return sc.nextLine();
    }

    static int countStates() {
        int c = 0;
        for (Node t = head; t != null; t = t.next) c++;
        return c;
    }

    static void type(String typed) {
        // typing after undo wipes the redo history
        if (current.next != null) {
            current.next = null;
            tail = current;
            size = countStates();
        }
        String newText = current.text.isEmpty() ? typed : current.text + " " + typed;
        Node n = new Node(newText);
        n.prev = tail;
        tail.next = n;
        tail = n;
        current = n;
        size++;

        // keep only the last MAX_STATES states
        if (size > MAX_STATES) {
            head = head.next;
            head.prev = null;
            size--;
        }
    }

    static void undo() {
        if (current.prev == null) {
            System.out.println("Nothing to undo.");
            return;
        }
        current = current.prev;
        System.out.println("Undo done.");
    }

    static void redo() {
        if (current.next == null) {
            System.out.println("Nothing to redo.");
            return;
        }
        current = current.next;
        System.out.println("Redo done.");
    }

    static void display() {
        System.out.println("Current text: \"" + current.text + "\"");
    }

    public static void main(String[] args) {
        head = tail = current = new Node(""); // initial empty state
        while (true) {
            System.out.println("\n--- Text Editor (Undo/Redo) ---");
            System.out.println("1. Type text");
            System.out.println("2. Undo");
            System.out.println("3. Redo");
            System.out.println("4. Display current text");
            System.out.println("0. Exit");
            int ch = readInt("Choice: ");
            switch (ch) {
                case 1: type(readStr("Enter text: ")); break;
                case 2: undo(); break;
                case 3: redo(); break;
                case 4: display(); break;
                case 0: return;
                default: System.out.println("Invalid choice!");
            }
        }
    }
}
