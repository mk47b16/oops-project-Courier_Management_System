# Viva / Explanation Guide

## 1. Main class flow
Main.java starts the program. It loads saved data, shows the menu, reads the user's choice and calls the appropriate method.

## 2. Person.java
Person is an abstract parent class. It contains common information: id, name and phone. The fields are private, so this demonstrates encapsulation. The parameterized constructor initializes these fields. displayRole() is abstract, so child classes must implement it.

## 3. Customer.java
Customer extends Person, so it inherits id, name, phone and methods from Person. It also has an Address. The displayRole() method is overridden to print Customer. This is method overriding.

## 4. DeliveryAgent.java
DeliveryAgent also extends Person. It adds area and availability. It overrides displayRole() to print Delivery Agent. It is another child class in the inheritance hierarchy.

## 5. Address.java
Address stores house number, street, city and pincode. It is used as an object inside Customer and Parcel. This is a simple example of composition/has-a relationship.

## 6. Chargeable.java
Chargeable is an interface. It declares calculateCharge(). Parcel implements this interface and provides the actual calculation. The interface says what operation is required; Parcel says how it is performed.

## 7. Parcel.java
Parcel is the main business object. It stores parcel information and contains Tracking, Payment and Address objects. It implements Chargeable. calculateCharge() is overridden from the interface. There are also overloaded calculateCharge methods with different parameters.

## 8. Tracking.java
Tracking stores a tracking ID and current status such as Booked, In Transit or Delivered.

## 9. Payment.java
Payment stores amount, payment method and paid status. It is kept simple so the project is easy to explain.

## 10. Courier.java
Courier manages ArrayLists of customers, delivery agents and parcels. It provides add, find, assign and update operations. findParcel() throws ParcelNotFoundException when the parcel does not exist.

## 11. ParcelNotFoundException.java
This is a user-defined checked exception. It extends Exception. It is used when a requested parcel ID cannot be found.

## 12. FileManager.java
FileManager uses BufferedWriter/FileWriter to save records and BufferedReader/FileReader to load them. The file is courier_data.txt. Each line starts with CUSTOMER, AGENT or PARCEL so the program knows what kind of record it is reading.

## 13. Important Java keywords
private = accessible only inside the class.
public = accessible from other classes.
extends = inheritance.
implements = implementing an interface.
abstract = incomplete class/method that requires child implementation.
@Override = tells Java that a child method is overriding a parent method.
this = refers to the current object.
super = calls the parent class constructor/method.
new = creates an object.
static = belongs to the class rather than an individual object.
try = code that may cause an exception.
catch = handles the exception.
throw = manually creates/raises an exception.
throws = tells the caller that a method may pass an exception to it.

## 14. Runtime polymorphism example
Person p = new Customer(...);
p.displayRole();

The reference type is Person, but the actual object is Customer. Java executes Customer's overridden displayRole() at runtime.

## 15. Method overloading example
calculateCharge()
calculateCharge(double extraCharge)
calculateCharge(double ratePerKg, boolean express)

The method name is the same, but parameter lists are different. This is compile-time polymorphism / method overloading.

## 16. Interface example
Chargeable c = new Parcel(...);
System.out.println(c.calculateCharge());

A Chargeable reference can refer to a Parcel object because Parcel implements Chargeable.

## 17. ArrayList explanation
ArrayList<Customer> customers = new ArrayList<>();

It creates a dynamic list that stores Customer objects. add() inserts an object and a for-each loop can read each object.

## 18. File handling explanation
FileWriter writes data to a file. BufferedWriter makes writing convenient and efficient. FileReader reads the file. BufferedReader reads it line by line.

## 19. Simple viva answers
Q: Why is Person abstract?
A: Because Person is a general concept. We do not need a generic Person object; we need specific people such as Customer and DeliveryAgent. It also lets us force child classes to define displayRole().

Q: Why use inheritance?
A: Customer and DeliveryAgent share id, name and phone, so these common features are placed in Person and reused through inheritance.

Q: Why use private variables?
A: To protect data and achieve encapsulation. Other classes access the data through getters and setters.

Q: Why use ArrayList?
A: The number of customers, agents and parcels can change while the program runs, so ArrayList is convenient because it can grow dynamically.

Q: Why use an interface?
A: Chargeable defines a common operation for calculating a charge without forcing the interface to contain the implementation details.

Q: Why use a custom exception?
A: ParcelNotFoundException gives a clear, meaningful error when a user enters a parcel ID that does not exist.

Q: What is the difference between overloading and overriding?
A: Overloading uses the same method name with different parameters in the same class. Overriding means a child class provides its own version of a parent method.

Q: What is this?
A: this refers to the current object.

Q: What is super()?
A: super() calls the constructor of the parent class.

Q: Why do we need file handling?
A: Without saving, records disappear when the program closes. File handling gives simple persistent storage.
