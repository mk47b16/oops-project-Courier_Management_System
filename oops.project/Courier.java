import java.util.ArrayList;

/**
 * Main service/manager class. It stores customers, agents and parcels.
 */
public class Courier {
    private ArrayList<Customer> customers;
    private ArrayList<DeliveryAgent> agents;
    private ArrayList<Parcel> parcels;

    public Courier() {
        customers = new ArrayList<>();
        agents = new ArrayList<>();
        parcels = new ArrayList<>();
    }

    public ArrayList<Customer> getCustomers() { return customers; }
    public ArrayList<DeliveryAgent> getAgents() { return agents; }
    public ArrayList<Parcel> getParcels() { return parcels; }

    public void addCustomer(Customer customer) {
        customers.add(customer);
    }

    public void addAgent(DeliveryAgent agent) {
        agents.add(agent);
    }

    public void addParcel(Parcel parcel) {
        parcels.add(parcel);
    }

    public Customer findCustomer(int id) {
        for (Customer c : customers) {
            if (c.getId() == id) return c;
        }
        return null;
    }

    public Parcel findParcel(int id) throws ParcelNotFoundException {
        for (Parcel p : parcels) {
            if (p.getParcelId() == id) return p;
        }
        throw new ParcelNotFoundException("Parcel with ID " + id + " was not found.");
    }

    public DeliveryAgent findAgent(int id) {
        for (DeliveryAgent a : agents) {
            if (a.getId() == id) return a;
        }
        return null;
    }

    /** Assigns an available agent to a parcel. */
    public boolean assignAgent(int parcelId, int agentId) throws ParcelNotFoundException {
        Parcel parcel = findParcel(parcelId);
        DeliveryAgent agent = findAgent(agentId);

        if (agent == null || !agent.isAvailable()) {
            return false;
        }

        parcel.setAgentId(agentId);
        agent.setAvailable(false);
        parcel.getTracking().updateStatus("Assigned to Agent");
        return true;
    }

    /** Updates tracking status. */
    public void updateStatus(int parcelId, String status) throws ParcelNotFoundException {
        Parcel parcel = findParcel(parcelId);
        parcel.getTracking().updateStatus(status);

        // When delivery is completed, the assigned agent becomes available again.
        if ("Delivered".equalsIgnoreCase(status) && parcel.getAgentId() != -1) {
            DeliveryAgent agent = findAgent(parcel.getAgentId());
            if (agent != null) {
                agent.setAvailable(true);
            }
        }
    }

    public void displayAllCustomers() {
        if (customers.isEmpty()) {
            System.out.println("No customers found.");
            return;
        }
        for (Customer c : customers) {
            c.displayDetails();
        }
    }

    public void displayAllAgents() {
        if (agents.isEmpty()) {
            System.out.println("No delivery agents found.");
            return;
        }
        for (DeliveryAgent a : agents) {
            a.displayDetails();
            System.out.println("----------------------------------------");
        }
    }

    public void displayAllParcels() {
        if (parcels.isEmpty()) {
            System.out.println("No parcels found.");
            return;
        }
        for (Parcel p : parcels) {
            p.displayDetails();
        }
    }
}
