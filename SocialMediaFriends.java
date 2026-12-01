import java.util.Scanner;

// Q7: Singly Linked List - Social Media Friend Connections
public class SocialMediaFriends {

    static class Node {
        int id, age;
        String name;
        int[] friends = new int[100]; // list of Friend IDs
        int friendCount = 0;
        Node next;

        Node(int id, String name, int age) {
            this.id = id;
            this.name = name;
            this.age = age;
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

    static void addUser(int id, String name, int age) {
        if (findUser(id) != null) {
            System.out.println("User ID already exists!");
            return;
        }
        Node n = new Node(id, name, age);
        if (head == null) {
            head = n;
            return;
        }
        Node t = head;
        while (t.next != null) t = t.next;
        t.next = n;
    }

    static Node findUser(int id) {
        for (Node t = head; t != null; t = t.next) {
            if (t.id == id) return t;
        }
        return null;
    }

    static boolean isFriend(Node u, int fid) {
        for (int i = 0; i < u.friendCount; i++) {
            if (u.friends[i] == fid) return true;
        }
        return false;
    }

    static void removeFriendId(Node u, int fid) {
        for (int i = 0; i < u.friendCount; i++) {
            if (u.friends[i] == fid) {
                u.friends[i] = u.friends[u.friendCount - 1];
                u.friendCount--;
                return;
            }
        }
    }

    static void addConnection(int a, int b) {
        Node u1 = findUser(a), u2 = findUser(b);
        if (u1 == null || u2 == null) {
            System.out.println("User not found!");
            return;
        }
        if (a == b) {
            System.out.println("Cannot befriend yourself!");
            return;
        }
        if (isFriend(u1, b)) {
            System.out.println("Already friends!");
            return;
        }
        u1.friends[u1.friendCount++] = b;
        u2.friends[u2.friendCount++] = a;
        System.out.println("Friend connection added.");
    }

    static void removeConnection(int a, int b) {
        Node u1 = findUser(a), u2 = findUser(b);
        if (u1 == null || u2 == null || !isFriend(u1, b)) {
            System.out.println("Connection not found!");
            return;
        }
        removeFriendId(u1, b);
        removeFriendId(u2, a);
        System.out.println("Friend connection removed.");
    }

    static void mutualFriends(int a, int b) {
        Node u1 = findUser(a), u2 = findUser(b);
        if (u1 == null || u2 == null) {
            System.out.println("User not found!");
            return;
        }
        boolean found = false;
        System.out.println("Mutual friends:");
        for (int i = 0; i < u1.friendCount; i++) {
            int fid = u1.friends[i];
            if (isFriend(u2, fid)) {
                Node f = findUser(fid);
                System.out.println("  " + f.id + " - " + f.name);
                found = true;
            }
        }
        if (!found) System.out.println("  None");
    }

    static void displayFriends(int id) {
        Node u = findUser(id);
        if (u == null) {
            System.out.println("User not found!");
            return;
        }
        if (u.friendCount == 0) {
            System.out.println(u.name + " has no friends.");
            return;
        }
        System.out.println("Friends of " + u.name + ":");
        for (int i = 0; i < u.friendCount; i++) {
            Node f = findUser(u.friends[i]);
            System.out.println("  " + f.id + " - " + f.name);
        }
    }

    static void searchById(int id) {
        Node u = findUser(id);
        if (u == null) System.out.println("User not found!");
        else System.out.println(u.id + " | " + u.name + " | Age " + u.age);
    }

    static void searchByName(String name) {
        boolean found = false;
        for (Node t = head; t != null; t = t.next) {
            if (t.name.equalsIgnoreCase(name)) {
                System.out.println(t.id + " | " + t.name + " | Age " + t.age);
                found = true;
            }
        }
        if (!found) System.out.println("User not found!");
    }

    static void countFriends() {
        if (head == null) {
            System.out.println("No users.");
            return;
        }
        for (Node t = head; t != null; t = t.next) {
            System.out.println(t.name + " (ID " + t.id + ") -> " + t.friendCount + " friend(s)");
        }
    }

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n--- Social Media Friend Connections ---");
            System.out.println("1. Add user");
            System.out.println("2. Add friend connection");
            System.out.println("3. Remove friend connection");
            System.out.println("4. Find mutual friends");
            System.out.println("5. Display friends of a user");
            System.out.println("6. Search user by ID");
            System.out.println("7. Search user by Name");
            System.out.println("8. Count friends of each user");
            System.out.println("0. Exit");
            int ch = readInt("Choice: ");
            switch (ch) {
                case 1:
                    int id = readInt("User ID: ");
                    String name = readStr("Name: ");
                    int age = readInt("Age: ");
                    addUser(id, name, age);
                    break;
                case 2:
                    int a = readInt("User ID 1: ");
                    addConnection(a, readInt("User ID 2: "));
                    break;
                case 3:
                    int c = readInt("User ID 1: ");
                    removeConnection(c, readInt("User ID 2: "));
                    break;
                case 4:
                    int x = readInt("User ID 1: ");
                    mutualFriends(x, readInt("User ID 2: "));
                    break;
                case 5: displayFriends(readInt("User ID: ")); break;
                case 6: searchById(readInt("User ID: ")); break;
                case 7: searchByName(readStr("Name: ")); break;
                case 8: countFriends(); break;
                case 0: return;
                default: System.out.println("Invalid choice!");
            }
        }
    }
}
