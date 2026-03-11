import java.util.*;

/*
========================================================
        QUICKWASH – DOORSTEP LAUNDRY SERVICE
        DSA IMPLEMENTATION (CO-WISE MAPPING)
========================================================

CO1 → Algorithm Analysis & Searching
CO2 → List ADT & Linked List
CO3 → Stack ADT
CO4 → Queue ADT
CO5 → Priority Queue (Heap)
CO6 → Hashing
CO7 → Trees (Heap Internally)
========================================================ragh
*/


// ===============================
// CO2: LIST ADT & LINKED LIST
// Order class represents List ADT element
// ===============================
class Order {
    int orderId;
    String customerName;
    String serviceType;
    int quantity;
    double totalPrice;
    boolean urgent;

    Order(int orderId, String customerName, String serviceType,
          int quantity, double totalPrice, boolean urgent) {
        this.orderId = orderId;
        this.customerName = customerName;
        this.serviceType = serviceType;
        this.quantity = quantity;
        this.totalPrice = totalPrice;
        this.urgent = urgent;
    }

    public String toString() {
        return "OrderID: " + orderId +
               ", Name: " + customerName +
               ", Service: " + serviceType +
               ", Qty: " + quantity +
               ", Total: ₹" + totalPrice +
               ", Urgent: " + urgent;
    }
}

public class QuickWashDSA {

    static Scanner sc = new Scanner(System.in);
    static int orderCounter = 1;

    // ============================================
    // CO2: LinkedList (List ADT Implementation)
    // Used to store all orders dynamically
    // ============================================
    static LinkedList<Order> orderList = new LinkedList<>();


    // ============================================
    // CO4: Queue ADT (FIFO Principle)
    // Used for pickup processing
    // ============================================
    static Queue<Order> pickupQueue = new LinkedList<>();


    // ============================================
    // CO3: Stack ADT
    // Used for Undo Cancel Feature
    // LIFO Principle
    // ============================================
    static Stack<Order> cancelStack = new Stack<>();


    // ============================================
    // CO6: Hashing (HashMap)
    // Fast Searching using Order ID (O(1))
    // ============================================
    static HashMap<Integer, Order> orderMap = new HashMap<>();


    // ============================================
    // CO5: Priority Queue (Binary Heap)
    // Urgent Orders handled first
    // Internally implemented using Heap (Tree)
    // ============================================
    static PriorityQueue<Order> urgentQueue =
            new PriorityQueue<>((a, b) ->
                    Double.compare(b.totalPrice, a.totalPrice));



    // ===============================
    // LOGIN MODULE
    // ===============================
    static void login() {
        System.out.println("===== QuickWash Login =====");
        System.out.print("Enter Your Name: ");
        String name = sc.nextLine();

        if (name.trim().isEmpty()) {
            System.out.println("Invalid Name! Access Denied.");
            System.exit(0);
        }

        System.out.println("Welcome " + name + " to QuickWash System!\n");
    }



    // ===============================
    // CO2 + CO4 + CO6 + CO5
    // ADD ORDER MODULE
    // ===============================
    static void addOrder() {

        System.out.print("Customer Name: ");
        sc.nextLine();
        String name = sc.nextLine();

        System.out.println("1. Wash & Fold (₹99/Kg)");
        System.out.println("2. Wash & Iron (₹149/Kg)");
        System.out.println("3. Dry Cleaning (₹199/Kg)");
        System.out.print("Enter Choice: ");
        int choice = sc.nextInt();

        String service;
        double pricePerKg;

        switch (choice) {
            case 1:
                service = "Wash & Fold";
                pricePerKg = 99;
                break;
            case 2:
                service = "Wash & Iron";
                pricePerKg = 149;
                break;
            case 3:
                service = "Dry Cleaning";
                pricePerKg = 199;
                break;
            default:
                System.out.println("Invalid Service!\n");
                return;
        }

        System.out.print("Quantity (Kg): ");
        int qty = sc.nextInt();

        System.out.print("Urgent? (true/false): ");
        boolean urgent = sc.nextBoolean();

        double total = pricePerKg * qty;

        Order order = new Order(orderCounter++, name, service, qty, total, urgent);

        // CO2: Insert into LinkedList
        orderList.add(order);

        // CO4: Insert into Queue
        pickupQueue.add(order);

        // CO6: Insert into HashMap
        orderMap.put(order.orderId, order);

        // CO5: Insert into Priority Queue (Heap)
        if (urgent)
            urgentQueue.add(order);

        System.out.println("Order Added Successfully!\n");
    }



    // ===============================
    // CO4: Queue Operation (FIFO)
    // PROCESS PICKUP
    // ===============================
    static void processPickup() {

        if (pickupQueue.isEmpty()) {
            System.out.println("No pickup orders.\n");
            return;
        }

        Order order = pickupQueue.poll();
        System.out.println("Processing: " + order + "\n");
    }



    // ===============================
    // CO1 + CO2 + CO3 
    // CANCEL ORDER
    // ===============================
    static void cancelOrder() {

        System.out.print("Enter Order ID to Cancel: ");
        int id = sc.nextInt();

        // CO1 : Searching using HashMap
        Order order = orderMap.get(id);

        if (order == null) {
            System.out.println("Order Not Found!\n");
            return;
        }

        // CO2: Remove from LinkedList
        orderList.remove(order);

        // CO4: Remove from Queue
        pickupQueue.remove(order);

        // CO5: Remove from PriorityQueue
        urgentQueue.remove(order);

        // CO6: Remove from HashMap
        orderMap.remove(id);

        // CO3: Push into Stack (Undo Support)
        cancelStack.push(order);

        System.out.println("Order Cancelled!\n");
    }



    // ===============================
    // CO3: Stack Operation (LIFO)
    // UNDO CANCEL
    // ===============================
    static void undoCancel() {

        if (cancelStack.isEmpty()) {
            System.out.println("No Cancelled Orders.\n");
            return;
        }

        Order order = cancelStack.pop();

        orderList.add(order);
        pickupQueue.add(order);
        orderMap.put(order.orderId, order);

        if (order.urgent)
            urgentQueue.add(order);

        System.out.println("Undo Successful!\n");
    }



    // ===============================
    // CO1 + CO6
    // SEARCH ORDER
    // ===============================
    static void searchOrder() {

        System.out.print("Enter Order ID: ");
        int id = sc.nextInt();

        Order order = orderMap.get(id);

        if (order == null)
            System.out.println("Order Not Found!\n");
        else
            System.out.println(order + "\n");
    }



    // ===============================
    // CO5: Heap Operation
    // SHOW URGENT ORDER
    // ===============================
    static void showUrgentOrders() {

        if (urgentQueue.isEmpty()) {
            System.out.println("No Urgent Orders.\n");
            return;
        }

        System.out.println("Top Urgent Order: " + urgentQueue.peek() + "\n");
    }



    // ===============================
    // CO2: Traversing LinkedList
    // DISPLAY ALL ORDERS
    // ===============================
    static void displayOrders() {

        if (orderList.isEmpty()) {
            System.out.println("No Orders Available.\n");
            return;
        }

        for (Order o : orderList)
            System.out.println(o);

        System.out.println();
    }



    // ===============================
    // MAIN METHOD
    // ===============================
    public static void main(String[] args) {

        login();

        int choice;

        do {
            System.out.println("===== QuickWash Menu =====");
            System.out.println("1. Add Order");
            System.out.println("2. Process Pickup");
            System.out.println("3. Cancel Order");
            System.out.println("4. Undo Cancel");
            System.out.println("5. Search Order");
            System.out.println("6. Show Urgent Order");
            System.out.println("7. Display All Orders");
            System.out.println("0. Exit");
            System.out.print("Enter Choice: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1: addOrder(); break;
                case 2: processPickup(); break;
                case 3: cancelOrder(); break;
                case 4: undoCancel(); break;
                case 5: searchOrder(); break;
                case 6: showUrgentOrders(); break;
                case 7: displayOrders(); break;
                case 0: System.out.println("Thank You for using QuickWash!"); break;
                default: System.out.println("Invalid Choice\n");
            }

        } while (choice != 0);

        sc.close();
    }
}