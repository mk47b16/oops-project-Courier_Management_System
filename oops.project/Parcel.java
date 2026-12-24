/**
 * Represents a courier parcel.
 * Implements Chargeable to demonstrate interfaces.
 */
public class Parcel implements Chargeable {
    private int parcelId;
    private String senderName;
    private String receiverName;
    private double weight;
    private String deliveryType;
    private double charge;
    private Address destination;
    private Tracking tracking;
    private Payment payment;
    private int agentId;

    public Parcel() {
        this.agentId = -1;
    }

    public Parcel(int parcelId, String senderName, String receiverName,
                  double weight, String deliveryType, Address destination) {
        this.parcelId = parcelId;
        this.senderName = senderName;
        this.receiverName = receiverName;
        this.weight = weight;
        this.deliveryType = deliveryType;
        this.destination = destination;
        this.tracking = new Tracking("TR" + parcelId);
        this.agentId = -1;
        this.charge = calculateCharge();
    }

    // Getters and setters demonstrate encapsulation.
    public int getParcelId() { return parcelId; }
    public void setParcelId(int parcelId) { this.parcelId = parcelId; }
    public String getSenderName() { return senderName; }
    public void setSenderName(String senderName) { this.senderName = senderName; }
    public String getReceiverName() { return receiverName; }
    public void setReceiverName(String receiverName) { this.receiverName = receiverName; }
    public double getWeight() { return weight; }
    public void setWeight(double weight) { this.weight = weight; }
    public String getDeliveryType() { return deliveryType; }
    public void setDeliveryType(String deliveryType) { this.deliveryType = deliveryType; }
    public double getCharge() { return charge; }
    public void setCharge(double charge) { this.charge = charge; }
    public Address getDestination() { return destination; }
    public void setDestination(Address destination) { this.destination = destination; }
    public Tracking getTracking() { return tracking; }
    public void setTracking(Tracking tracking) { this.tracking = tracking; }
    public Payment getPayment() { return payment; }
    public void setPayment(Payment payment) { this.payment = payment; }
    public int getAgentId() { return agentId; }
    public void setAgentId(int agentId) { this.agentId = agentId; }

    /** Normal charge: Rs. 50 per kg, minimum Rs. 50. */
    @Override
    public double calculateCharge() {
        double base = Math.max(50.0, weight * 50.0);
        if ("Express".equalsIgnoreCase(deliveryType)) {
            base += 50.0;
        }
        return base;
    }

    /** Overloaded method: allows a custom extra service charge. */
    public double calculateCharge(double extraCharge) {
        return calculateCharge() + extraCharge;
    }

    /** Second overloaded method: calculates using a special rate per kg. */
    public double calculateCharge(double ratePerKg, boolean express) {
        double base = Math.max(50.0, weight * ratePerKg);
        if (express) {
            base += 50.0;
        }
        return base;
    }

    public void displayDetails() {
        System.out.println("----------------------------------------");
        System.out.println("Parcel ID       : " + parcelId);
        System.out.println("Sender          : " + senderName);
        System.out.println("Receiver        : " + receiverName);
        System.out.println("Weight          : " + weight + " kg");
        System.out.println("Delivery Type   : " + deliveryType);
        System.out.println("Charge          : Rs. " + String.format("%.2f", charge));
        System.out.println("Tracking ID     : " + tracking.getTrackingId());
        System.out.println("Status          : " + tracking.getStatus());
        System.out.println("Destination     : " + destination);
        System.out.println("Agent ID        : " + (agentId == -1 ? "Not assigned" : agentId));
        System.out.println("Payment         : " + (payment == null ? "Pending" : payment.getMethod() + " / Paid"));
    }
}
