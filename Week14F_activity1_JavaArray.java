import java.util.Scanner;

public class Week14F_activity1_JavaArray {
    static Scanner lalagyan = new Scanner(System.in);

    public static void main(String[] args) {

        program10();
    }
    
// Program 1
    static void program1() {
        System.out.println("Exam Score Statistics");
        
        System.out.print("Students: ");
        int n_stu = lalagyan.nextInt();

        if (n_stu > 50 || n_stu <= 0) {
            System.out.println("Please enter a number between 1 and 50.");
            return;
        }

        int[] scores = new int[n_stu];
        int sum = 0;

        for (int i = 0; i < n_stu; i++) {
            System.out.print("Score for student " + (i + 1) + ": ");
            scores[i] = lalagyan.nextInt();
            sum += scores[i];
        }

        int highest = scores[0];
        int lowest = scores[0];

        for (int i = 1; i < n_stu; i++) {
            if (scores[i] > highest) {
                highest = scores[i];
            }
            if (scores[i] < lowest) {
                lowest = scores[i];
            }
        }

        double average = (double) sum / n_stu;

        System.out.println("\n--- Results ---");
        System.out.println("Average: " + average);
        System.out.println("Highest: " + highest);
        System.out.println("Lowest: " + lowest);
    }

// Program 2
    static void program2() {
        String[] names = {"Notebook", "Pen", "Folder", "USB"};
            int[] reorder = {5, 10, 5, 2};
            int[] target = {20, 30, 20, 10};
            int[] stock = new int[4];

        System.out.println("=== Store Stock Reorder Report ===");
        for (int i = 0; i < names.length; i++) {
            while (true) {
                System.out.print("Enter stock for " + names[i] + " (0 - 10000): ");
                int qty = lalagyan.nextInt();
                if (qty >= 0 && qty <= 10000) {
                    stock[i] = qty;
                    break;
                }
                System.out.println("Invalid stock. Must be between 0 and 10000.");
            }
        }

        int totalStock = 0;
        int totalSuggestedOrder = 0;

        System.out.println("\nProduct\t\tStock\tReorder\tTarget\tStatus\t\tSuggested Order");
        for (int i = 0; i < names.length; i++) {
            totalStock += stock[i];
            boolean needsReorder = stock[i] <= reorder[i];
            int suggested = needsReorder ? (target[i] - stock[i]) : 0;
            totalSuggestedOrder += suggested;

            System.out.printf("%-10s\t%d\t%d\t%d\t%-12s\t%d%n",
                    names[i], stock[i], reorder[i], target[i],
                    (needsReorder ? "REORDER" : "OK"), suggested);
        }

        System.out.println("\nTotal units in stock: " + totalStock);
        System.out.println("Total suggested order: " + totalSuggestedOrder);
    }
// Program 3
    static void program3() {
        int[][] sales = new int[3][5];
        int[] branchTotals = new int[3];
        int[] dayTotals = new int[5];
        int grandTotal = 0;

        System.out.println("=== Branch Sales Matrix ===");
        for (int b = 0; b < 3; b++) {
            for (int d = 0; d < 5; d++) {
                while (true) {
                    System.out.print("Branch " + (b + 1) + ", Day " + (d + 1) + " sales (0 - 1000000): ");
                    int val = lalagyan.nextInt();
                    if (val >= 0 && val <= 1000000) {
                        sales[b][d] = val;
                        branchTotals[b] += val;
                        dayTotals[d] += val;
                        grandTotal += val;
                        break;
                    }
                    System.out.println("Invalid amount. Enter 0 to 1000000.");
                }
            }
        }

        System.out.println("\n--- Sales Summary ---");
        for (int b = 0; b < 3; b++) {
            System.out.print("Branch " + (b + 1) + ": ");
            for (int d = 0; d < 5; d++) {
                System.out.print(sales[b][d] + "\t");
            }
            System.out.println("| Total: PHP " + branchTotals[b]);
        }

        System.out.print("Day Totals: ");
        for (int d = 0; d < 5; d++) {
            System.out.print("Day " + (d + 1) + ": " + dayTotals[d] + "  ");
        }
        System.out.println("\nGrand Total: PHP " + grandTotal);

        int maxBranchTotal = branchTotals[0];
        for (int b = 1; b < 3; b++) {
            if (branchTotals[b] > maxBranchTotal) {
                maxBranchTotal = branchTotals[b];
            }
        }

        System.out.print("Highest Branch Total (PHP " + maxBranchTotal + "): ");
        for (int b = 0; b < 3; b++) {
            if (branchTotals[b] == maxBranchTotal) {
                System.out.print("Branch " + (b + 1) + " ");
            }
        }
        System.out.println();
    }

// Program 4
    static void program4() {
        int[][] seats = new int[4][5];
        int available = 20;

        while (true) {
            System.out.println("\n=== Classroom Seat Map (0=Available, 1=Booked) ===");
            for (int r = 0; r < 4; r++) {
                System.out.print("Row " + (r + 1) + ": ");
                for (int c = 0; c < 5; c++) {
                    System.out.print(seats[r][c] + " ");
                }
                System.out.println();
            }
            System.out.println("Available seats: " + available);
            System.out.println("1. Book  2. Cancel  3. Display  4. Exit");
            System.out.print("Choice: ");
            int choice = lalagyan.nextInt();

            if (choice == 4) break;
            if (choice == 3) continue;

            if (choice == 1 || choice == 2) {
                System.out.print("Enter row (1-4): ");
                int r = lalagyan.nextInt() - 1;
                System.out.print("Enter column (1-5): ");
                int c = lalagyan.nextInt() - 1;

                if (r < 0 || r >= 4 || c < 0 || c >= 5) {
                    System.out.println("Invalid seat coordinates.");
                    continue;
                }

                if (choice == 1) {
                    if (seats[r][c] == 1) {
                        System.out.println("Seat is already occupied.");
                    } else {
                        seats[r][c] = 1;
                        available--;
                        System.out.println("Seat booked successfully.");
                    }
                } else {
                    if (seats[r][c] == 0) {
                        System.out.println("Seat is already empty.");
                    } else {
                        seats[r][c] = 0;
                        available++;
                        System.out.println("Booking cancelled.");
                    }
                }
            } else {
                System.out.println("Invalid menu choice.");
            }
        }
    }

// Program 5
    static void program5() {
        int[][] temperatures = new int[3][4];
        int maxTemp = -21;

        System.out.println("=== Temperature Monitoring (-20 to 60 C) ===");
        for (int s = 0; s < 3; s++) {
            for (int p = 0; p < 4; p++) {
                while (true) {
                    System.out.print("Sensor " + (s + 1) + ", Period " + (p + 1) + ": ");
                    int temp = lalagyan.nextInt();
                    if (temp >= -20 && temp <= 60) {
                        temperatures[s][p] = temp;
                        if (temp > maxTemp) maxTemp = temp;
                        break;
                    }
                    System.out.println("Invalid reading. Must be between -20 and 60.");
                }
            }
        }

        System.out.println("\n--- Sensor Averages ---");
        for (int s = 0; s < 3; s++) {
            int sum = 0;
            for (int p = 0; p < 4; p++) {
                sum += temperatures[s][p];
            }
            System.out.printf("Sensor %d Average: %.2f C%n", (s + 1), (sum / 4.0));
        }

        System.out.println("\n--- High Temperature Alerts (> 35 C) ---");
        boolean anyAlert = false;
        for (int s = 0; s < 3; s++) {
            for (int p = 0; p < 4; p++) {
                if (temperatures[s][p] > 35) {
                    System.out.println("Alert: " + temperatures[s][p] + " C at Sensor " + (s + 1) + ", Period " + (p + 1));
                    anyAlert = true;
                }
            }
        }
        if (!anyAlert) System.out.println("None.");

        System.out.println("\nMaximum Temperature: " + maxTemp + " C at:");
        for (int s = 0; s < 3; s++) {
            for (int p = 0; p < 4; p++) {
                if (temperatures[s][p] == maxTemp) {
                    System.out.println("- Sensor " + (s + 1) + ", Period " + (p + 1));
                }
            }
        }
    }

// Program 6
    static void program6() {
        String[] names = {"USB", "Notebook", "Pen", "Folder"};
        int[] prices = {350, 200, 20, 15};
        int[] stock = {10, 10, 20, 20};
        int[] cart = new int[4];

        while (true) {
            System.out.println("\n=== Shop Menu ===");
            for (int i = 0; i < 4; i++) {
                System.out.println((i + 1) + ". " + names[i] + " - PHP " + prices[i] + " (Stock: " + stock[i] + ")");
            }
            System.out.println("\n1. Add Item  2. Remove Item  3. View Cart  4. Pay  5. Cancel");
            System.out.print("Choice: ");
            int choice = lalagyan.nextInt();

            if (choice == 5) {
                System.out.println("Sale cancelled. Stock unchanged.");
                break;
            } else if (choice == 1) {
                System.out.print("Product number (1-4): ");
                int idx = lalagyan.nextInt() - 1;
                if (idx < 0 || idx >= 4) {
                    System.out.println("Invalid product.");
                    continue;
                }
                System.out.print("Quantity to add: ");
                int qty = lalagyan.nextInt();
                if (qty <= 0 || cart[idx] + qty > stock[idx]) {
                    System.out.println("Invalid quantity or exceeds available stock.");
                } else {
                    cart[idx] += qty;
                    System.out.println("Added to cart.");
                }
            } else if (choice == 2) {
                System.out.print("Product number (1-4): ");
                int idx = lalagyan.nextInt() - 1;
                if (idx < 0 || idx >= 4) {
                    System.out.println("Invalid product.");
                    continue;
                }
                System.out.print("Quantity to remove: ");
                int qty = lalagyan.nextInt();
                if (qty <= 0 || qty > cart[idx]) {
                    System.out.println("Invalid removal quantity.");
                } else {
                    cart[idx] -= qty;
                    System.out.println("Removed from cart.");
                }
            } else if (choice == 3 || choice == 4) {
                long subtotalCentavos = 0;
                boolean empty = true;
                System.out.println("\n--- Current Cart ---");
                for (int i = 0; i < 4; i++) {
                    if (cart[i] > 0) {
                        empty = false;
                        long lineCentavos = (long) cart[i] * prices[i] * 100;
                        subtotalCentavos += lineCentavos;
                        System.out.printf("%s x%d = PHP %.2f%n", names[i], cart[i], lineCentavos / 100.0);
                    }
                }
                if (empty) {
                    System.out.println("Cart is empty.");
                    continue;
                }

                long discountCentavos = 0;
                if (subtotalCentavos >= 100000) { // PHP 1000.00 in centavos
                    discountCentavos = (subtotalCentavos * 10 + 50) / 100; // Half-up rounding
                }
                long finalCentavos = subtotalCentavos - discountCentavos;

                System.out.printf("Subtotal: PHP %.2f%n", subtotalCentavos / 100.0);
                System.out.printf("Discount: PHP %.2f%n", discountCentavos / 100.0);
                System.out.printf("Total Due: PHP %.2f%n", finalCentavos / 100.0);

                if (choice == 4) {
                    System.out.print("Enter cash payment in whole pesos: ");
                    long cashPesos = lalagyan.nextLong();
                    long cashCentavos = cashPesos * 100;

                    if (cashCentavos < finalCentavos) {
                        System.out.println("Insufficient payment. Cart and stock unchanged.");
                    } else {
                        for (int i = 0; i < 4; i++) {
                            stock[i] -= cart[i];
                        }
                        long changeCentavos = cashCentavos - finalCentavos;
                        System.out.println("\n=== OFFICIAL RECEIPT ===");
                        for (int i = 0; i < 4; i++) {
                            if (cart[i] > 0) {
                                System.out.printf("%s x%d - PHP %.2f%n", names[i], cart[i], (cart[i] * prices[i]));
                            }
                        }
                        System.out.printf("Subtotal: PHP %.2f%n", subtotalCentavos / 100.0);
                        System.out.printf("Discount: PHP %.2f%n", discountCentavos / 100.0);
                        System.out.printf("Total:    PHP %.2f%n", finalCentavos / 100.0);
                        System.out.printf("Cash:     PHP %.2f%n", cashCentavos / 100.0);
                        System.out.printf("Change:   PHP %.2f%n", changeCentavos / 100.0);
                        break;
                    }
                }
            }
        }
    }

    // Program 7
    static void program7() {
        int[][] stock = {
            {20, 30, 40, 50},
            {15, 25, 35, 45},
            {10, 20, 30, 40}
        };
        int[][] history = new int[50][4];
        int historyCount = 0;

        while (true) {
            System.out.println("\n=== Warehouse Stock ===");
            int[] productTotals = new int[4];
            for (int w = 0; w < 3; w++) {
                System.out.print("Warehouse " + (w + 1) + ": ");
                for (int p = 0; p < 4; p++) {
                    System.out.print(stock[w][p] + "\t");
                    productTotals[p] += stock[w][p];
                }
                System.out.println();
            }
            System.out.print("Totals:      ");
            for (int p = 0; p < 4; p++) {
                System.out.print(productTotals[p] + "\t");
            }
            System.out.println("\n\n1. Transfer  2. Display Stock  3. Show History  4. Exit");
            System.out.print("Choice: ");
            int choice = lalagyan.nextInt();

            if (choice == 4) break;
            if (choice == 2) continue;

            if (choice == 3) {
                System.out.println("\n--- Transfer Audit Trail ---");
                if (historyCount == 0) {
                    System.out.println("No transfers recorded.");
                } else {
                    for (int i = 0; i < historyCount; i++) {
                        System.out.printf("#%d: From WH %d -> WH %d | Product %d | Qty: %d%n",
                                (i + 1), history[i][0], history[i][1], history[i][2], history[i][3]);
                    }
                }
            } else if (choice == 1) {
                if (historyCount >= 50) {
                    System.out.println("Transfer rejected: Audit history is full (50 records max).");
                    continue;
                }
                System.out.print("Source Warehouse (1-3): ");
                int src = lalagyan.nextInt() - 1;
                System.out.print("Destination Warehouse (1-3): ");
                int dst = lalagyan.nextInt() - 1;
                System.out.print("Product (1-4): ");
                int prod = lalagyan.nextInt() - 1;
                System.out.print("Quantity: ");
                int qty = lalagyan.nextInt();

                if (src < 0 || src >= 3 || dst < 0 || dst >= 3 || prod < 0 || prod >= 4) {
                    System.out.println("Invalid warehouse or product selection.");
                } else if (src == dst) {
                    System.out.println("Transfer rejected: Source and destination must be different.");
                } else if (qty <= 0 || qty > stock[src][prod]) {
                    System.out.println("Transfer rejected: Insufficient source stock.");
                } else if (stock[dst][prod] + qty > 1000) {
                    System.out.println("Transfer rejected: Exceeds destination capacity of 1000.");
                } else {
                    stock[src][prod] -= qty;
                    stock[dst][prod] += qty;
                    history[historyCount][0] = src + 1;
                    history[historyCount][1] = dst + 1;
                    history[historyCount][2] = prod + 1;
                    history[historyCount][3] = qty;
                    historyCount++;
                    System.out.println("Transfer successful.");
                }
            }
        }
    }

// Program 8
    static void program8() {
        int n;
        while (true) {
            System.out.print("Enter number of students (2 - 10): ");
            n = lalagyan.nextInt();
            if (n >= 2 && n <= 10) break;
            System.out.println("Invalid count. Must be between 2 and 10.");
        }

        int[][] marks = new int[n][4];
        double[] average = new double[n];
        boolean[] qualified = new boolean[n];
        int[] order = new int[n];

        for (int i = 0; i < n; i++) {
            order[i] = i;
            int sum = 0;
            boolean allAbove60 = true;
            System.out.println("Student " + (i + 1) + " scores (0 - 100):");
            for (int s = 0; s < 4; s++) {
                while (true) {
                    System.out.print("  Subject " + (s + 1) + ": ");
                    int score = lalagyan.nextInt();
                    if (score >= 0 && score <= 100) {
                        marks[i][s] = score;
                        sum += score;
                        if (score < 60) allAbove60 = false;
                        break;
                    }
                    System.out.println("  Invalid score. Enter 0 to 100.");
                }
            }
            average[i] = sum / 4.0;
            qualified[i] = (average[i] >= 75.0) && allAbove60;
        }

        // Manual bubble sort on index array by descending average
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                if (average[order[j]] < average[order[j + 1]]) {
                    int temp = order[j];
                    order[j] = order[j + 1];
                    order[j + 1] = temp;
                }
            }
        }

        System.out.println("\n=== Student Rankings ===");
        int currentRank = 1;
        for (int i = 0; i < n; i++) {
            if (i > 0 && average[order[i]] < average[order[i - 1]]) {
                currentRank = i + 1;
            }
            int idx = order[i];
            System.out.printf("Rank %d: Student %d | Avg: %.2f | %s%n",
                    currentRank, (idx + 1), average[idx], (qualified[idx] ? "Qualified" : "Not Qualified"));
        }

        double[] subjAvg = new double[4];
        double minSubjAvg = 101.0;
        System.out.println("\n=== Subject Averages ===");
        for (int s = 0; s < 4; s++) {
            int sum = 0;
            for (int i = 0; i < n; i++) {
                sum += marks[i][s];
            }
            subjAvg[s] = (double) sum / n;
            if (subjAvg[s] < minSubjAvg) minSubjAvg = subjAvg[s];
            System.out.printf("Subject %d: %.2f%n", (s + 1), subjAvg[s]);
        }

        System.out.print("Subject(s) requiring support (Lowest Avg " + String.format("%.2f", minSubjAvg) + "): ");
        for (int s = 0; s < 4; s++) {
            if (subjAvg[s] == minSubjAvg) {
                System.out.print("Subject " + (s + 1) + " ");
            }
        }
        System.out.println();
    }

// Program 9
    static void program9() {
        int[][] seats = new int[5][8];
        int nextBookingId = 1;
        int availableSeats = 40;

        while (true) {
            System.out.println("\n=== Theater Seat Map (0 = Free, >0 = Booking ID) ===");
            for (int r = 0; r < 5; r++) {
                System.out.print("Row " + (r + 1) + ": ");
                for (int c = 0; c < 8; c++) {
                    System.out.printf("%2d ", seats[r][c]);
                }
                System.out.println();
            }
            System.out.println("Available seats: " + availableSeats);
            System.out.println("1. Book Group  2. Cancel by ID  3. Display  4. Exit");
            System.out.print("Choice: ");
            int choice = lalagyan.nextInt();

            if (choice == 4) break;
            if (choice == 3) continue;

            if (choice == 1) {
                System.out.print("Enter group size (1 - 8): ");
                int groupSize = lalagyan.nextInt();
                if (groupSize < 1 || groupSize > 8) {
                    System.out.println("Invalid group size. Must be 1 to 8.");
                    continue;
                }

                boolean booked = false;
                for (int r = 0; r < 5 && !booked; r++) {
                    int consecutive = 0;
                    for (int c = 0; c < 8; c++) {
                        if (seats[r][c] == 0) {
                            consecutive++;
                            if (consecutive == groupSize) {
                                int startCol = c - groupSize + 1;
                                for (int k = startCol; k <= c; k++) {
                                    seats[r][k] = nextBookingId;
                                }
                                System.out.println("Booked! Assigned Booking ID: " + nextBookingId +
                                        " (Row " + (r + 1) + ", Seats " + (startCol + 1) + "-" + (c + 1) + ")");
                                nextBookingId++;
                                availableSeats -= groupSize;
                                booked = true;
                                break;
                            }
                        } else {
                            consecutive = 0;
                        }
                    }
                }

                if (!booked) {
                    System.out.println("Unable to find " + groupSize + " consecutive seats in any row.");
                }
            } else if (choice == 2) {
                System.out.print("Enter Booking ID to cancel: ");
                int targetId = lalagyan.nextInt();
                if (targetId <= 0) {
                    System.out.println("Invalid Booking ID.");
                    continue;
                }

                int freed = 0;
                for (int r = 0; r < 5; r++) {
                    for (int c = 0; c < 8; c++) {
                        if (seats[r][c] == targetId) {
                            seats[r][c] = 0;
                            freed++;
                        }
                    }
                }

                if (freed > 0) {
                    availableSeats += freed;
                    System.out.println("Cancelled Booking ID " + targetId + ". Freed " + freed + " seat(s).");
                } else {
                    System.out.println("Booking ID not found or already cancelled.");
                }
            }
        }
    }

    // Program 10
    static void program10() {
        Scanner lalagyan = new Scanner(System.in);

        int[][] received = new int[3][7];
        int[][] demand = new int[3][7];
        int[][] sold = new int[3][7];
        int[][] closing = new int[3][7];

        int[] stock = {10, 15, 20};
        int[] start = {10, 15, 20};
        int[] reorder = {5, 5, 5};
        int[] price = {100, 50, 25};

        for (int d = 0; d < 7; d++) {
            for (int p = 0; p < 3; p++) {
                System.out.println("Day: " + (d + 1) + " | Product: " + (p + 1));
                received[p][d] = readInt(lalagyan, "Delivery: ", 0, 1000);
                demand[p][d] = readInt(lalagyan, "Demand: ", 0, 1000);

                int available = stock[p] + received[p][d];
                if (demand[p][d] < available) {
                    sold[p][d] = demand[p][d];
                } else {
                    sold[p][d] = available;
                }

                int lost = demand[p][d] - sold[p][d];
                closing[p][d] = available - sold[p][d];
                stock[p] = closing[p][d];

                System.out.println("Sold = " + sold[p][d] + " Lost = " + lost + " Closing = " + closing[p][d]);
            }
        }

        int[] dayRevenue = new int[7];
        for (int p = 0; p < 3; p++) {
            int totalSold = 0, totalLost = 0, totalReceived = 0;
            for (int d = 0; d < 7; d++) {
                totalSold += sold[p][d];
                totalLost += demand[p][d] - sold[p][d];
                totalReceived += received[p][d];
                dayRevenue[d] += sold[p][d] * price[p];
            }
            boolean balanced = (start[p] + totalReceived - totalSold == stock[p]);
            System.out.println("Product " + (p + 1) + " sold=" + totalSold + " lost=" + totalLost
                    + " revenue PHP " + (totalSold * price[p]) + " final=" + stock[p]
                    + " balanced=" + balanced);
            if (stock[p] <= reorder[p]) {
                System.out.println("LOW STOCK product " + (p + 1));
            }
        }

        int best = dayRevenue[0];
        for (int d = 0; d < 7; d++) {
            System.out.println("Day " + (d + 1) + " revenue PHP " + dayRevenue[d]);
            if (dayRevenue[d] > best) best = dayRevenue[d];
        }
        System.out.print("Highest revenue day:");
        for (int d = 0; d < 7; d++) {
            if (dayRevenue[d] == best) System.out.print(" " + (d + 1));
        }
        System.out.println();
    }


    public static int readInt(Scanner lalagyan, String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            if (lalagyan.hasNextInt()) {
                int val = lalagyan.nextInt();
                if (val >= min && val <= max) {
                    return val;
                }
            } else {
                lalagyan.next();
            }
            System.out.println("Invalid input. Enter a number from " + min + " to " + max + ".");
        }
    }

}
