public class DeliveryAgent extends Person {
    private String area;
    private boolean available;

    public DeliveryAgent() {
    }

    public DeliveryAgent(int id, String name, String phone, String area) {
        super(id, name, phone);
        this.area = area;
        this.available = true;
    }

    public String getArea() {
        return area;
    }

    public void setArea(String area) {
        this.area = area;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    @Override
    public void displayRole() {
        System.out.println("Role  : Delivery Agent");
    }

    public void displayDetails() {
        displayBasicDetails();
        displayRole();
        System.out.println("Area  : " + area);
        System.out.println("Available: " + (available ? "Yes" : "No"));
    }
}


