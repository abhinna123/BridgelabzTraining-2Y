import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

// Q9: Circular Linked List - Online Ticket Reservation System
public class TicketReservation {

    static class Node {
        int ticketId, seat;
        String customer, movie, bookingTime;
        Node next;

        Node(int ticketId, String customer, String movie, int seat, String bookingTime) {
            this.ticketId = ticketId;
            this.customer = customer;
            this.movie = movie;
            this.seat = seat;
            this.bookingTime = bookingTime;
        }
    }

    static Node head = null, tail = null;
    static Scanner sc = new Scanner(System.in);

    static int readInt(String msg) {
        System.out.print(msg);
        return Integer.parseInt(sc.nextLine().trim());
    }

    static String readStr(String msg) {
        System.out.print(msg);
        return sc.nextLine().trim();
    }

    static boolean exists(int id) {
        if (head == null) return false;
        Node t = head;
        do {
            if (t.ticketId == id) return true;
            t = t.next;
        } while (t != head);
        return false;
    }

    static void addTicket(int id, String customer, String movie, int seat) {
        if (exists(id)) {
            System.out.println("Ticket ID already exists!");
            return;
        }
        String time = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm"));
        Node n = new Node(id, customer, movie, seat, time);
        if (head == null) {
            n.next = n;
            head = tail = n;
        } else {
            tail.next = n;
            n.next = head;
            tail = n;
        }
        System.out.println("Ticket booked at " + time);
    }

    static void removeTicket(int id) {
        if (head == null) {
            System.out.println("No tickets!");
            return;
        }
        Node prev = tail, curr = head;
        do {
            if (curr.ticketId == id) {
                if (curr == head && curr == tail) {
                    head = tail = null;
                } else {
                    prev.next = curr.next;
                    if (curr == head) head = curr.next;
                    if (curr == tail) tail = prev;
                }
                System.out.println("Ticket cancelled.");
                return;
            }
            prev = curr;
            curr = curr.next;
        } while (curr != head);
        System.out.println("Ticket not found!");
    }

    static void print(Node t) {
        System.out.println(t.ticketId + " | " + t.customer + " | " + t.movie
                + " | Seat " + t.seat + " | " + t.bookingTime);
    }

    static void display() {
        if (head == null) {
            System.out.println("No tickets.");
            return;
        }
        Node t = head;
        do {
            print(t);
            t = t.next;
        } while (t != head);
    }

    static void searchByCustomer(String name) {
        if (head == null) {
            System.out.println("No tickets.");
            return;
        }
        boolean found = false;
        Node t = head;
        do {
            if (t.customer.equalsIgnoreCase(name)) {
                print(t);
                found = true;
            }
            t = t.next;
        } while (t != head);
        if (!found) System.out.println("No ticket found.");
    }

    static void searchByMovie(String movie) {
        if (head == null) {
            System.out.println("No tickets.");
            return;
        }
        boolean found = false;
        Node t = head;
        do {
            if (t.movie.equalsIgnoreCase(movie)) {
                print(t);
                found = true;
            }
            t = t.next;
        } while (t != head);
        if (!found) System.out.println("No ticket found.");
    }

    static int count() {
        if (head == null) return 0;
        int c = 0;
        Node t = head;
        do {
            c++;
            t = t.next;
        } while (t != head);
        return c;
    }

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n--- Online Ticket Reservation ---");
            System.out.println("1. Book ticket");
            System.out.println("2. Cancel ticket by ID");
            System.out.println("3. Display all tickets");
            System.out.println("4. Search by Customer Name");
            System.out.println("5. Search by Movie Name");
            System.out.println("6. Total booked tickets");
            System.out.println("0. Exit");
            int ch = readInt("Choice: ");
            switch (ch) {
                case 1:
                    int id = readInt("Ticket ID: ");
                    String cust = readStr("Customer Name: ");
                    String movie = readStr("Movie Name: ");
                    int seat = readInt("Seat Number: ");
                    addTicket(id, cust, movie, seat);
                    break;
                case 2: removeTicket(readInt("Ticket ID: ")); break;
                case 3: display(); break;
                case 4: searchByCustomer(readStr("Customer Name: ")); break;
                case 5: searchByMovie(readStr("Movie Name: ")); break;
                case 6: System.out.println("Total tickets: " + count()); break;
                case 0: return;
                default: System.out.println("Invalid choice!");
            }
        }
    }
}
