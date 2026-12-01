import java.util.Scanner;

// Q4: Singly Linked List - Inventory Management System
public class InventoryManagement {

    static class Node {
        String name;
        int id, qty;
        double price;
        Node next;

        Node(String name, int id, int qty, double price) {
            this.name = name;
            this.id = id;
            this.qty = qty;
            this.price = price;
        }
    }

    static Node head = null;
    static Scanner sc = new Scanner(System.in);

    static int readInt(String msg) {
        System.out.print(msg);
        return Integer.parseInt(sc.nextLine().trim());
    }

    static double readDouble(String msg) {
        System.out.print(msg);
        return Double.parseDouble(sc.nextLine().trim());
    }

    static String readStr(String msg) {
        System.out.print(msg);
        return sc.nextLine().trim();
    }

    static Node readItem() {
        String name = readStr("Item Name: ");
        int id = readInt("Item ID: ");
        int qty = readInt("Quantity: ");
        double price = readDouble("Price: ");
        return new Node(name, id, qty, price);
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

    static void removeById(int id) {
        if (head == null) {
            System.out.println("Inventory is empty!");
            return;
        }
        if (head.id == id) {
            head = head.next;
            System.out.println("Item removed.");
            return;
        }
        Node t = head;
        while (t.next != null && t.next.id != id) t = t.next;
        if (t.next == null) {
            System.out.println("Item not found!");
            return;
        }
        t.next = t.next.next;
        System.out.println("Item removed.");
    }

    static void updateQuantity(int id, int qty) {
        for (Node t = head; t != null; t = t.next) {
            if (t.id == id) {
                t.qty = qty;
                System.out.println("Quantity updated.");
                return;
            }
        }
        System.out.println("Item not found!");
    }

    static void print(Node t) {
        System.out.println(t.id + " | " + t.name + " | Qty " + t.qty + " | Rs." + t.price);
    }

    static void searchById(int id) {
        for (Node t = head; t != null; t = t.next) {
            if (t.id == id) {
                print(t);
                return;
            }
        }
        System.out.println("Item not found!");
    }

    static void searchByName(String name) {
        boolean found = false;
        for (Node t = head; t != null; t = t.next) {
            if (t.name.equalsIgnoreCase(name)) {
                print(t);
                found = true;
            }
        }
        if (!found) System.out.println("Item not found!");
    }

    static void totalValue() {
        double total = 0;
        for (Node t = head; t != null; t = t.next) total += t.price * t.qty;
        System.out.println("Total inventory value: Rs." + total);
    }

    static void display() {
        if (head == null) {
            System.out.println("Inventory is empty.");
            return;
        }
        for (Node t = head; t != null; t = t.next) print(t);
    }

    // ---------- Merge Sort on Linked List ----------
    static boolean goesFirst(Node a, Node b, boolean byName, boolean asc) {
        int c;
        if (byName) c = a.name.compareToIgnoreCase(b.name);
        else c = Double.compare(a.price, b.price);
        return asc ? c <= 0 : c >= 0;
    }

    static Node merge(Node a, Node b, boolean byName, boolean asc) {
        Node dummy = new Node("", 0, 0, 0);
        Node t = dummy;
        while (a != null && b != null) {
            if (goesFirst(a, b, byName, asc)) {
                t.next = a;
                a = a.next;
            } else {
                t.next = b;
                b = b.next;
            }
            t = t.next;
        }
        t.next = (a != null) ? a : b;
        return dummy.next;
    }

    static Node mergeSort(Node h, boolean byName, boolean asc) {
        if (h == null || h.next == null) return h;
        Node slow = h, fast = h.next;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        Node second = slow.next;
        slow.next = null;
        return merge(mergeSort(h, byName, asc), mergeSort(second, byName, asc), byName, asc);
    }

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n--- Inventory Management ---");
            System.out.println("1. Add at beginning");
            System.out.println("2. Add at end");
            System.out.println("3. Add at position");
            System.out.println("4. Remove by Item ID");
            System.out.println("5. Update quantity");
            System.out.println("6. Search by Item ID");
            System.out.println("7. Search by Item Name");
            System.out.println("8. Total inventory value");
            System.out.println("9. Sort inventory");
            System.out.println("10. Display all");
            System.out.println("0. Exit");
            int ch = readInt("Choice: ");
            switch (ch) {
                case 1: addBeginning(readItem()); break;
                case 2: addEnd(readItem()); break;
                case 3:
                    int pos = readInt("Position: ");
                    addAtPosition(readItem(), pos);
                    break;
                case 4: removeById(readInt("Item ID: ")); break;
                case 5:
                    int id = readInt("Item ID: ");
                    updateQuantity(id, readInt("New quantity: "));
                    break;
                case 6: searchById(readInt("Item ID: ")); break;
                case 7: searchByName(readStr("Item Name: ")); break;
                case 8: totalValue(); break;
                case 9:
                    boolean byName = readInt("Sort by (1) Name  (2) Price: ") == 1;
                    boolean asc = readInt("Order (1) Ascending  (2) Descending: ") == 1;
                    head = mergeSort(head, byName, asc);
                    System.out.println("Sorted:");
                    display();
                    break;
                case 10: display(); break;
                case 0: return;
                default: System.out.println("Invalid choice!");
            }
        }
    }
}
