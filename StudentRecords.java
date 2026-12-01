import java.util.Scanner;

// Q1: Singly Linked List - Student Record Management
public class StudentRecords {

    static class Node {
        int roll, age;
        String name, grade;
        Node next;

        Node(int roll, String name, int age, String grade) {
            this.roll = roll;
            this.name = name;
            this.age = age;
            this.grade = grade;
        }
    }

    static Node head = null;
    static Scanner sc = new Scanner(System.in);

    static int readInt(String msg) {
        System.out.print(msg);
        return Integer.parseInt(sc.nextLine().trim());
    }

    static String readStr(String msg) {
        System.out.print(msg);
        return sc.nextLine().trim();
    }

    static Node readStudent() {
        int roll = readInt("Roll Number: ");
        String name = readStr("Name: ");
        int age = readInt("Age: ");
        String grade = readStr("Grade: ");
        return new Node(roll, name, age, grade);
    }

    static void addBeginning(Node n) {
        n.next = head;
        head = n;
    }

    static void addEnd(Node n) {
        if (head == null) {
            head = n;
            return;
        }
        Node t = head;
        while (t.next != null) t = t.next;
        t.next = n;
    }

    static void addAtPosition(Node n, int pos) {
        if (pos <= 1) {
            addBeginning(n);
            return;
        }
        Node t = head;
        for (int i = 1; i < pos - 1 && t != null; i++) t = t.next;
        if (t == null) {
            System.out.println("Invalid position!");
            return;
        }
        n.next = t.next;
        t.next = n;
    }

    static void deleteByRoll(int roll) {
        if (head == null) {
            System.out.println("List is empty!");
            return;
        }
        if (head.roll == roll) {
            head = head.next;
            System.out.println("Record deleted.");
            return;
        }
        Node t = head;
        while (t.next != null && t.next.roll != roll) t = t.next;
        if (t.next == null) {
            System.out.println("Student not found!");
            return;
        }
        t.next = t.next.next;
        System.out.println("Record deleted.");
    }

    static Node search(int roll) {
        Node t = head;
        while (t != null) {
            if (t.roll == roll) return t;
            t = t.next;
        }
        return null;
    }

    static void display() {
        if (head == null) {
            System.out.println("No records.");
            return;
        }
        Node t = head;
        System.out.println("Roll\tName\tAge\tGrade");
        while (t != null) {
            System.out.println(t.roll + "\t" + t.name + "\t" + t.age + "\t" + t.grade);
            t = t.next;
        }
    }

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n--- Student Record Management ---");
            System.out.println("1. Add at beginning");
            System.out.println("2. Add at end");
            System.out.println("3. Add at position");
            System.out.println("4. Delete by Roll Number");
            System.out.println("5. Search by Roll Number");
            System.out.println("6. Display all");
            System.out.println("7. Update grade");
            System.out.println("0. Exit");
            int ch = readInt("Choice: ");
            switch (ch) {
                case 1: addBeginning(readStudent()); break;
                case 2: addEnd(readStudent()); break;
                case 3:
                    int pos = readInt("Position: ");
                    addAtPosition(readStudent(), pos);
                    break;
                case 4: deleteByRoll(readInt("Roll Number to delete: ")); break;
                case 5:
                    Node f = search(readInt("Roll Number to search: "));
                    if (f == null) System.out.println("Student not found!");
                    else System.out.println(f.roll + " | " + f.name + " | " + f.age + " | " + f.grade);
                    break;
                case 6: display(); break;
                case 7:
                    Node u = search(readInt("Roll Number: "));
                    if (u == null) System.out.println("Student not found!");
                    else {
                        u.grade = readStr("New grade: ");
                        System.out.println("Grade updated.");
                    }
                    break;
                case 0: return;
                default: System.out.println("Invalid choice!");
            }
        }
    }
}
