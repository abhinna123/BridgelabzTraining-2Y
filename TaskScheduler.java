import java.util.Scanner;

// Q3: Circular Linked List - Task Scheduler
public class TaskScheduler {

    static class Node {
        int id, priority;
        String name, dueDate;
        Node next;

        Node(int id, String name, int priority, String dueDate) {
            this.id = id;
            this.name = name;
            this.priority = priority;
            this.dueDate = dueDate;
        }
    }

    static Node head = null, tail = null, current = null;
    static Scanner sc = new Scanner(System.in);

    static int readInt(String msg) {
        System.out.print(msg);
        return Integer.parseInt(sc.nextLine().trim());
    }

    static String readStr(String msg) {
        System.out.print(msg);
        return sc.nextLine().trim();
    }

    static Node readTask() {
        int id = readInt("Task ID: ");
        String name = readStr("Task Name: ");
        int priority = readInt("Priority: ");
        String due = readStr("Due Date: ");
        return new Node(id, name, priority, due);
    }

    static int size() {
        if (head == null) return 0;
        int c = 0;
        Node t = head;
        do {
            c++;
            t = t.next;
        } while (t != head);
        return c;
    }

    static void addBeginning(Node n) {
        if (head == null) {
            n.next = n;
            head = tail = current = n;
            return;
        }
        n.next = head;
        tail.next = n;
        head = n;
    }

    static void addEnd(Node n) {
        if (head == null) {
            n.next = n;
            head = tail = current = n;
            return;
        }
        tail.next = n;
        n.next = head;
        tail = n;
    }

    static void addAtPosition(Node n, int pos) {
        int size = size();
        if (pos <= 1) {
            addBeginning(n);
        } else if (pos == size + 1) {
            addEnd(n);
        } else if (pos > size + 1) {
            System.out.println("Invalid position!");
        } else {
            Node t = head;
            for (int i = 1; i < pos - 1; i++) t = t.next;
            n.next = t.next;
            t.next = n;
        }
    }

    static void removeById(int id) {
        if (head == null) {
            System.out.println("No tasks!");
            return;
        }
        Node prev = tail, curr = head;
        do {
            if (curr.id == id) {
                if (curr == head && curr == tail) {
                    head = tail = current = null;
                } else {
                    prev.next = curr.next;
                    if (curr == head) head = curr.next;
                    if (curr == tail) tail = prev;
                    if (current == curr) current = curr.next;
                }
                System.out.println("Task removed.");
                return;
            }
            prev = curr;
            curr = curr.next;
        } while (curr != head);
        System.out.println("Task not found!");
    }

    static void print(Node t) {
        System.out.println(t.id + " | " + t.name + " | Priority " + t.priority + " | Due " + t.dueDate);
    }

    static void viewCurrent() {
        if (current == null) {
            System.out.println("No tasks!");
            return;
        }
        System.out.print("Current task: ");
        print(current);
    }

    static void moveNext() {
        if (current == null) {
            System.out.println("No tasks!");
            return;
        }
        current = current.next;
        System.out.println("Moved to next task.");
        viewCurrent();
    }

    static void displayAll() {
        if (head == null) {
            System.out.println("No tasks!");
            return;
        }
        Node t = head;
        do {
            print(t);
            t = t.next;
        } while (t != head);
    }

    static void searchByPriority(int p) {
        if (head == null) {
            System.out.println("No tasks!");
            return;
        }
        boolean found = false;
        Node t = head;
        do {
            if (t.priority == p) {
                print(t);
                found = true;
            }
            t = t.next;
        } while (t != head);
        if (!found) System.out.println("No task with this priority.");
    }

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n--- Task Scheduler ---");
            System.out.println("1. Add at beginning");
            System.out.println("2. Add at end");
            System.out.println("3. Add at position");
            System.out.println("4. Remove by Task ID");
            System.out.println("5. View current task");
            System.out.println("6. Move to next task");
            System.out.println("7. Display all tasks");
            System.out.println("8. Search by Priority");
            System.out.println("0. Exit");
            int ch = readInt("Choice: ");
            switch (ch) {
                case 1: addBeginning(readTask()); break;
                case 2: addEnd(readTask()); break;
                case 3:
                    int pos = readInt("Position: ");
                    addAtPosition(readTask(), pos);
                    break;
                case 4: removeById(readInt("Task ID to remove: ")); break;
                case 5: viewCurrent(); break;
                case 6: moveNext(); break;
                case 7: displayAll(); break;
                case 8: searchByPriority(readInt("Priority: ")); break;
                case 0: return;
                default: System.out.println("Invalid choice!");
            }
        }
    }
}
