import java.io.IOException;
import java.util.Scanner;

/** Entry point of the Courier Management System. */
public class Main {
    private static final Scanner sc = new Scanner(System.in);
    private static final Courier courier = new Courier();

    public static void main(String[] args) {
        try {
            FileManager.loadData(courier);
        } catch (IOException e) {
            System.out.println("Could not load old data: " + e.getMessage());
        }

        // Default records make the first demonstration easier.
        if (courier.getAgents().isEmpty()) {
            courier.addAgent(new DeliveryAgent(1, "Amit Sharma", "9876543210", "Delhi"));
            courier.addAgent(new DeliveryAgent(2, "Riya Patel", "9876501234", "Noida"));
        }

        while (true) {
            showMenu();
            int choice = readInt("Enter your choice: ");

            try {
                switch (choice) {
                    case 1:
                        addCustomer();
                        break;
                    case 2:
                        addAgent();
                        break;
                    case 3:
                        bookParcel();
                        break;
                    case 4:
                        calculateCharge();
                        break;
                    case 5:
                        assignAgent();
                        break;
                    case 6:
                        updateStatus();
                        break;
                    case 7:
                        trackParcel();
                        break;
                    case 8:
                        courier.displayAllCustomers();
                        break;
                    case 9:
                        courier.displayAllAgents();
                        break;
                    case 10:
                        courier.displayAllParcels();
                        break;
                    case 11:
                        FileManager.saveData(courier);
                        break;
                    case 12:
                        FileManager.saveData(courier);
                        System.out.println("Thank you for using the Courier Management System!");
                        sc.close();
                        return;
                    default:
                        System.out.println("Invalid choice. Please select 1 to 12.");
                }
            } catch (IOException e) {
                System.out.println("File error: " + e.getMessage());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private static void showMenu() {
        System.out.println("\n============================================");
        System.out.println("        COURIER MANAGEMENT SYSTEM");
        System.out.println("============================================");
        System.out.println("1.  Add Customer");
        System.out.println("2.  Add Delivery Agent");
        System.out.println("3.  Book Parcel");
        System.out.println("4.  Calculate Parcel Charge");
        System.out.println("5.  Assign Delivery Agent");
        System.out.println("6.  Update Parcel Status");
        System.out.println("7.  Track Parcel");
        System.out.println("8.  Display All Customers");
        System.out.println("9.  Display All Delivery Agents");
        System.out.println("10. Display All Parcels");
        System.out.println("11. Save Data");
        System.out.println("12. Exit");
        System.out.println("============================================");
    }

    private static void addCustomer() {
        System.out.println("\n--- Add Customer ---");
        int id = readInt("Customer ID: ");
        String name = readText("Name: ");
        String phone = readText("Phone: ");
        Address address = readAddress();

        if (courier.findCustomer(id) != null) {
            System.out.println("Customer ID already exists.");
            return;
        }

        courier.addCustomer(new Customer(id, name, phone, address));
        System.out.println("Customer added successfully.");
    }

    private static void addAgent() {
        System.out.println("\n--- Add Delivery Agent ---");
        int id = readInt("Agent ID: ");
        String name = readText("Name: ");
        String phone = readText("Phone: ");
        String area = readText("Area: ");

        if (courier.findAgent(id) != null) {
            System.out.println("Agent ID already exists.");
            return;
        }

        courier.addAgent(new DeliveryAgent(id, name, phone, area));
        System.out.println("Delivery agent added successfully.");
    }

    private static void bookParcel() {
        System.out.println("\n--- Book Parcel ---");
        int id = readInt("Parcel ID: ");

        try {
            courier.findParcel(id);
            System.out.println("Parcel ID already exists.");
            return;
        } catch (ParcelNotFoundException ignored) {
            // ID is free, so continue booking.
        }

        String sender = readText("Sender name: ");
        String receiver = readText("Receiver name: ");
        double weight = readDouble("Weight (kg): ");

        if (weight <= 0) {
            System.out.println("Weight must be greater than 0.");
            return;
        }

        String type = readText("Delivery type (Normal/Express): ");
        if (!type.equalsIgnoreCase("Express")) {
            type = "Normal";
        } else {
            type = "Express";
        }

        Address destination = readAddress();
        Parcel parcel = new Parcel(id, sender, receiver, weight, type, destination);
        courier.addParcel(parcel);

        String paymentMethod = readText("Payment method (Cash/UPI/Card): ");
        parcel.setPayment(new Payment(parcel.getCharge(), paymentMethod));

        System.out.println("\nParcel booked successfully!");
        System.out.println("Tracking ID: " + parcel.getTracking().getTrackingId());
        System.out.println("Delivery Charge: Rs. " + String.format("%.2f", parcel.getCharge()));
    }

    private static void calculateCharge() throws ParcelNotFoundException {
        int id = readInt("Enter Parcel ID: ");
        Parcel parcel = courier.findParcel(id);
        parcel.setCharge(parcel.calculateCharge());

        System.out.println("Normal calculated charge: Rs. " + String.format("%.2f", parcel.calculateCharge()));
        System.out.println("With Rs. 20 extra service: Rs. "
                + String.format("%.2f", parcel.calculateCharge(20)));
    }

    private static void assignAgent() throws ParcelNotFoundException {
        int parcelId = readInt("Parcel ID: ");
        int agentId = readInt("Agent ID: ");

        if (courier.assignAgent(parcelId, agentId)) {
            System.out.println("Agent assigned successfully.");
        } else {
            System.out.println("Agent not found or not available.");
        }
    }

    private static void updateStatus() throws ParcelNotFoundException {
        int parcelId = readInt("Parcel ID: ");
        String status = readText("New status (Booked/Picked Up/In Transit/Out for Delivery/Delivered): ");
        courier.updateStatus(parcelId, status);
        System.out.println("Parcel status updated successfully.");
    }

    private static void trackParcel() throws ParcelNotFoundException {
        int parcelId = readInt("Enter Parcel ID: ");
        Parcel parcel = courier.findParcel(parcelId);
        parcel.displayDetails();
    }

    private static Address readAddress() {
        System.out.println("Enter destination address:");
        String house = readText("House/Flat No: ");
        String street = readText("Street: ");
        String city = readText("City: ");
        String pincode = readText("Pincode: ");
        return new Address(house, street, city, pincode);
    }

    private static String readText(String message) {
        System.out.print(message);
        return sc.nextLine().trim();
    }

    private static int readInt(String message) {
        while (true) {
            try {
                System.out.print(message);
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid integer.");
            }
        }
    }

    private static double readDouble(String message) {
        while (true) {
            try {
                System.out.print(message);
                return Double.parseDouble(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }
}
