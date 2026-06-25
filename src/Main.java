import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        BSTRestaurant bst = new BSTRestaurant();
        DeliveryGraph graph = new DeliveryGraph(5);

        graph.addEdge(0, 1);
        graph.addEdge(0, 2);
        graph.addEdge(1, 3);
        graph.addEdge(2, 4);

        int choice;

        // Welcome Banner
        System.out.println("╔══════════════════════════════════════════════╗");
        System.out.println("║        : FOODCHAIN SMART DELIVERY :         ║");
        System.out.println("║    Restaurant Logistics Optimization System ║");
        System.out.println("╠══════════════════════════════════════════════╣");
        System.out.println("║ Developed using Advanced DSA Concepts       ║");
        System.out.println("║ BST | Graph | Dijkstra | DP | Segment Tree  ║");
        System.out.println("╚══════════════════════════════════════════════╝");

        do {
            System.out.println("\n::::::::::::::::::::::::::::::");
            System.out.println("      ADMIN CONTROL PANEL");
            System.out.println("::::::::::::::::::::::::::::::");

            System.out.println("\n╔════════ MAIN MENU ════════╗");
            System.out.println("║ 1 : Add Restaurant        ║");
            System.out.println("║ 2 : View Restaurants      ║");
            System.out.println("║ 3 : Order Analytics       ║");
            System.out.println("║ 4 : Delivery Network      ║");
            System.out.println("║ 5 : Route Optimization    ║");
            System.out.println("║ 6 : Profit Optimization   ║");
            System.out.println("║ 7 : Daily Summary Report  ║");
            System.out.println("║ 8 : Customer Satisfaction ║");
            System.out.println("║ 9 : Delivery Partner Info ║");
            System.out.println("║10 : Peak Hour Analysis    ║");
            System.out.println("║11 : Revenue Graph         ║");
            System.out.println("║12 : Exit                  ║");
            System.out.println("╚═══════════════════════════╝");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Restaurant ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Restaurant Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Rating: ");
                    double rating = sc.nextDouble();

                    bst.root = bst.insert(bst.root,
                            new Restaurant(id, name, rating));

                    System.out.println("\n: Restaurant Added Successfully!");
                    break;

                case 2:
                    System.out.println("\n: Restaurants in Sorted Order:");
                    bst.inorder(bst.root);
                    break;

                case 3:
                    System.out.print("Enter number of days: ");
                    int n = sc.nextInt();

                    int[] orders = new int[n];

                    System.out.println("Enter orders:");
                    for (int i = 0; i < n; i++) {
                        System.out.print("Day " + (i + 1) + ": ");
                        orders[i] = sc.nextInt();
                    }

                    SegmentTree st = new SegmentTree(orders);

                    System.out.print("Enter start day: ");
                    int l = sc.nextInt();

                    System.out.print("Enter end day: ");
                    int r = sc.nextInt();

                    int result = st.query(0, 0, n - 1, l - 1, r - 1);

                    System.out.println("\n: Total Orders = " + result);
                    break;

                case 4:
                    System.out.println("\n: Delivery Network Created.");
                    System.out.println("BFS Traversal:");
                    graph.BFS(0);
                    System.out.println();
                    break;

                case 5:
                    int matrix[][] = {
                            {0, 2, 4, 0, 0},
                            {2, 0, 1, 7, 0},
                            {4, 1, 0, 3, 5},
                            {0, 7, 3, 0, 2},
                            {0, 0, 5, 2, 0}
                    };

                    Dijkstra d = new Dijkstra();

                    System.out.println("\n: Fastest Delivery Routes:");
                    d.shortestPath(matrix, 0);
                    break;

                case 6:
                    System.out.print("Enter Delivery Capacity: ");
                    int W = sc.nextInt();

                    System.out.print("Enter number of orders: ");
                    int m = sc.nextInt();

                    int wt[] = new int[m];
                    int val[] = new int[m];

                    for (int i = 0; i < m; i++) {
                        System.out.print("Order " + (i + 1) + " Weight: ");
                        wt[i] = sc.nextInt();

                        System.out.print("Order " + (i + 1) + " Profit: ");
                        val[i] = sc.nextInt();
                    }

                    ZeroOneKnapsack k = new ZeroOneKnapsack();

                    System.out.println("\n: Maximum Profit = Rs." +
                            k.knapsack(W, wt, val, m));
                    break;

                case 7:
                    System.out.println("\n╔════════ DAILY REPORT ════════╗");
                    System.out.println(" Total Restaurants   : 5");
                    System.out.println(" Total Orders Today  : 124");
                    System.out.println(" Completed Deliveries: 110");
                    System.out.println(" Pending Deliveries  : 14");
                    System.out.println(" Total Revenue       : Rs.24560");
                    System.out.println(" Most Ordered Food   : Biryani");
                    System.out.println(" Best Restaurant     : Pizza Hub");
                    System.out.println("╚══════════════════════════════╝");
                    break;

                case 8:
                    System.out.println("\nCUSTOMER SATISFACTION REPORT");
                    System.out.println("--------------------------------");
                    System.out.println("Average Rating       : 4.6");
                    System.out.println("Positive Reviews     : 92%");
                    System.out.println("Late Deliveries      : 8%");
                    System.out.println("Returning Customers  : 76%");
                    break;

                case 9:
                    System.out.println("\nDELIVERY PARTNER STATUS");
                    System.out.println("--------------------------------");
                    System.out.println("101   Rahul   Available");
                    System.out.println("102   Priya   Delivering");
                    System.out.println("103   Arjun   Available");
                    break;

                case 10:
                    System.out.println("\nPEAK HOUR ANALYSIS");
                    System.out.println("--------------------------------");
                    System.out.println("12 PM - 2 PM   : 45 Orders");
                    System.out.println("6 PM - 9 PM    : 70 Orders");
                    System.out.println("Most Busy Time : Evening");
                    break;

                case 11:
                    System.out.println("\nWEEKLY REVENUE GRAPH");
                    System.out.println("--------------------------------");
                    System.out.println("Mon  #######        Rs.3000");
                    System.out.println("Tue  #########      Rs.4200");
                    System.out.println("Wed  ######         Rs.2800");
                    System.out.println("Thu  ##########     Rs.5000");
                    System.out.println("Fri  ###########    Rs.6200");
                    System.out.println("Sat  #############  Rs.7500");
                    System.out.println("Sun  ############   Rs.6800");
                    break;

                case 12:
                    System.out.println("\n╔════════════════════════════════╗");
                    System.out.println("║   Thank you for using FoodChain║");
                    System.out.println("║   Smart Delivery Optimized     ║");
                    System.out.println("╚════════════════════════════════╝");
                    break;

                default:
                    System.out.println(": Invalid Choice!");
            }

        } while (choice != 12);

        sc.close();
    }
}