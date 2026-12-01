import java.util.LinkedList;
import java.util.Scanner;

public class Problem09CustomHashMap {
    static class Entry {
        int key;
        String value;

        Entry(int key, String value) {
            this.key = key;
            this.value = value;
        }
    }

    static class MyHashMap {
        private final LinkedList<Entry>[] buckets;

        @SuppressWarnings("unchecked")
        MyHashMap(int capacity) {
            buckets = new LinkedList[capacity];
            for (int i = 0; i < capacity; i++) {
                buckets[i] = new LinkedList<>();
            }
        }

        private int getIndex(int key) {
            return Math.floorMod(Integer.hashCode(key), buckets.length);
        }

        public void put(int key, String value) {
            LinkedList<Entry> bucket = buckets[getIndex(key)];

            for (Entry entry : bucket) {
                if (entry.key == key) {
                    entry.value = value;
                    return;
                }
            }
            bucket.add(new Entry(key, value));
        }

        public String get(int key) {
            for (Entry entry : buckets[getIndex(key)]) {
                if (entry.key == key) {
                    return entry.value;
                }
            }
            return null;
        }

        public void remove(int key) {
            buckets[getIndex(key)].removeIf(entry -> entry.key == key);
        }

        public void display() {
            for (LinkedList<Entry> bucket : buckets) {
                for (Entry entry : bucket) {
                    System.out.println(entry.key + " = " + entry.value);
                }
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        MyHashMap map = new MyHashMap(10);

        while (true) {
            System.out.println("\\n1. Insert/Update  2. Get  3. Delete  4. Display  5. Exit");
            System.out.print("Choose option: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter integer key: ");
                    int key = sc.nextInt();
                    System.out.print("Enter value: ");
                    String value = sc.next();
                    map.put(key, value);
                    System.out.println("Value inserted/updated.");
                    break;
                case 2:
                    System.out.print("Enter key: ");
                    System.out.println("Value = " + map.get(sc.nextInt()));
                    break;
                case 3:
                    System.out.print("Enter key: ");
                    map.remove(sc.nextInt());
                    System.out.println("Delete operation completed.");
                    break;
                case 4:
                    map.display();
                    break;
                case 5:
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}
