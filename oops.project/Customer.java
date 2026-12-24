public class Customer extends Person {
    private Address address;

    public Customer() {
    }

    public Customer(int id, String name, String phone, Address address) {
        super(id, name, phone);
        this.address = address;
    }

    public Address getAddress() {
        return address;
    }

    public void setAddress(Address address) {
        this.address = address;
    }

    @Override
    public void displayRole() {
        System.out.println("Role  : Customer");
    }

    public void displayDetails() {
        displayBasicDetails();
        displayRole();
        System.out.println("Address: " + address);
    }
}
