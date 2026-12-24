/** Stores the current tracking information of a parcel. */
public class Tracking {
    private String trackingId;
    private String status;

    public Tracking() {
    }

    public Tracking(String trackingId) {
        this.trackingId = trackingId;
        this.status = "Booked";
    }

    public Tracking(String trackingId, String status) {
        this.trackingId = trackingId;
        this.status = status;
    }

    public String getTrackingId() {
        return trackingId;
    }

    public void setTrackingId(String trackingId) {
        this.trackingId = trackingId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void updateStatus(String status) {
        this.status = status;
    }
}
