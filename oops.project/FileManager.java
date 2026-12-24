import java.io.*;

/**
 * Simple text-file persistence.
 * The program saves important records in courier_data.txt.
 */
public class FileManager {
    private static final String FILE_NAME = "courier_data.txt";

    public static void saveData(Courier courier) throws IOException {
        BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME));

        // CUSTOMER|id|name|phone|house|street|city|pincode
        for (Customer c : courier.getCustomers()) {
            Address a = c.getAddress();
            writer.write("CUSTOMER|" + c.getId() + "|" + safe(c.getName()) + "|" + safe(c.getPhone())
                    + "|" + safe(a.getHouseNo()) + "|" + safe(a.getStreet()) + "|"
                    + safe(a.getCity()) + "|" + safe(a.getPincode()));
            writer.newLine();
        }

        // AGENT|id|name|phone|area|available
        for (DeliveryAgent a : courier.getAgents()) {
            writer.write("AGENT|" + a.getId() + "|" + safe(a.getName()) + "|" + safe(a.getPhone())
                    + "|" + safe(a.getArea()) + "|" + a.isAvailable());
            writer.newLine();
        }

        // PARCEL|id|sender|receiver|weight|type|house|street|city|pincode|charge|status|agentId|paymentMethod
        for (Parcel p : courier.getParcels()) {
            Address a = p.getDestination();
            String paymentMethod = p.getPayment() == null ? "" : p.getPayment().getMethod();
            writer.write("PARCEL|" + p.getParcelId() + "|" + safe(p.getSenderName()) + "|"
                    + safe(p.getReceiverName()) + "|" + p.getWeight() + "|" + safe(p.getDeliveryType())
                    + "|" + safe(a.getHouseNo()) + "|" + safe(a.getStreet()) + "|" + safe(a.getCity())
                    + "|" + safe(a.getPincode()) + "|" + p.getCharge() + "|"
                    + safe(p.getTracking().getStatus()) + "|" + p.getAgentId() + "|" + safe(paymentMethod));
            writer.newLine();
        }

        writer.close();
        System.out.println("Data saved successfully to " + FILE_NAME);
    }

    public static void loadData(Courier courier) throws IOException {
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            return;
        }

        BufferedReader reader = new BufferedReader(new FileReader(file));
        String line;

        while ((line = reader.readLine()) != null) {
            try {
                String[] parts = line.split("\\|", -1);

                if (parts[0].equals("CUSTOMER") && parts.length >= 8) {
                    Address address = new Address(parts[4], parts[5], parts[6], parts[7]);
                    Customer c = new Customer(Integer.parseInt(parts[1]), parts[2], parts[3], address);
                    courier.addCustomer(c);
                } else if (parts[0].equals("AGENT") && parts.length >= 6) {
                    DeliveryAgent a = new DeliveryAgent(Integer.parseInt(parts[1]), parts[2], parts[3], parts[4]);
                    a.setAvailable(Boolean.parseBoolean(parts[5]));
                    courier.addAgent(a);
                } else if (parts[0].equals("PARCEL") && parts.length >= 14) {
                    Address address = new Address(parts[6], parts[7], parts[8], parts[9]);
                    Parcel p = new Parcel(Integer.parseInt(parts[1]), parts[2], parts[3],
                            Double.parseDouble(parts[4]), parts[5], address);
                    p.setCharge(Double.parseDouble(parts[10]));
                    p.setTracking(new Tracking("TR" + p.getParcelId(), parts[11]));
                    p.setAgentId(Integer.parseInt(parts[12]));
                    if (!parts[13].isEmpty()) {
                        p.setPayment(new Payment(p.getCharge(), parts[13]));
                    }
                    courier.addParcel(p);
                }
            } catch (Exception ignored) {
                // Ignore one malformed record instead of stopping the whole program.
            }
        }
        reader.close();
    }

    private static String safe(String value) {
        if (value == null) return "";
        return value.replace("|", "/");
    }
}
