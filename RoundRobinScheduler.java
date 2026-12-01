import java.util.Scanner;

// Q6: Circular Linked List - Round Robin CPU Scheduling
// (All processes are assumed to arrive at time 0)
public class RoundRobinScheduler {

    static class Node {
        int pid, burst, priority, remaining;
        Node next;

        Node(int pid, int burst, int priority) {
            this.pid = pid;
            this.burst = burst;
            this.priority = priority;
            this.remaining = burst;
        }
    }

    static Node tail = null; // tail.next = head (first process)
    static Scanner sc = new Scanner(System.in);

    static int readInt(String msg) {
        System.out.print(msg);
        return Integer.parseInt(sc.nextLine().trim());
    }

    static int size() {
        if (tail == null) return 0;
        int c = 0;
        Node t = tail.next;
        do {
            c++;
            t = t.next;
        } while (t != tail.next);
        return c;
    }

    static void addProcess(Node n) {
        if (tail == null) {
            n.next = n;
            tail = n;
            return;
        }
        n.next = tail.next;
        tail.next = n;
        tail = n;
    }

    static void removeById(int pid) {
        if (tail == null) {
            System.out.println("No processes!");
            return;
        }
        Node prev = tail, curr = tail.next;
        do {
            if (curr.pid == pid) {
                if (curr == curr.next) {
                    tail = null;
                } else {
                    prev.next = curr.next;
                    if (curr == tail) tail = prev;
                }
                System.out.println("Process removed.");
                return;
            }
            prev = curr;
            curr = curr.next;
        } while (curr != tail.next);
        System.out.println("Process not found!");
    }

    static void display() {
        if (tail == null) {
            System.out.println("  (queue is empty)");
            return;
        }
        Node t = tail.next;
        do {
            System.out.println("  P" + t.pid + " | Remaining " + t.remaining + " | Priority " + t.priority);
            t = t.next;
        } while (t != tail.next);
    }

    static void simulate(int quantum) {
        if (tail == null) {
            System.out.println("No processes!");
            return;
        }
        int totalProcesses = size();
        int time = 0, round = 1;
        double totalWT = 0, totalTAT = 0;

        while (tail != null) {
            System.out.println("\n--- Round " + round + " ---");
            int n = size();
            Node prev = tail, curr = tail.next;
            for (int i = 0; i < n; i++) {
                Node nextNode = curr.next;
                int run = Math.min(quantum, curr.remaining);
                System.out.println("P" + curr.pid + " runs from " + time + " to " + (time + run));
                time += run;
                curr.remaining -= run;

                if (curr.remaining == 0) {
                    int tat = time;              // arrival time = 0
                    int wt = tat - curr.burst;
                    System.out.println("P" + curr.pid + " finished. TAT=" + tat + ", WT=" + wt);
                    totalTAT += tat;
                    totalWT += wt;
                    // remove curr from circular list
                    if (curr == curr.next) {
                        tail = null;
                    } else {
                        prev.next = curr.next;
                        if (curr == tail) tail = prev;
                    }
                } else {
                    prev = curr;
                }
                curr = nextNode;
            }
            System.out.println("Queue after round " + round + ":");
            display();
            round++;
        }
        System.out.println("\nAverage Waiting Time    = " + (totalWT / totalProcesses));
        System.out.println("Average Turn-around Time = " + (totalTAT / totalProcesses));
    }

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n--- Round Robin Scheduler ---");
            System.out.println("1. Add process (at end)");
            System.out.println("2. Remove process by ID");
            System.out.println("3. Display queue");
            System.out.println("4. Simulate Round Robin");
            System.out.println("0. Exit");
            int ch = readInt("Choice: ");
            switch (ch) {
                case 1:
                    int pid = readInt("Process ID: ");
                    int burst = readInt("Burst Time: ");
                    int pr = readInt("Priority: ");
                    addProcess(new Node(pid, burst, pr));
                    break;
                case 2: removeById(readInt("Process ID: ")); break;
                case 3: display(); break;
                case 4: simulate(readInt("Time quantum: ")); break;
                case 0: return;
                default: System.out.println("Invalid choice!");
            }
        }
    }
}
