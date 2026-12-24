# oops-project-Courier_Management_System


# Courier Management System - Java Mini Project

## Topic
Courier Management System (Topic 19)

## Language
100% Core Java. No database, framework, GUI or external library is required.

## Main features
- Add customers
- Add delivery agents
- Book parcels
- Calculate delivery charges
- Assign agents
- Update parcel status
- Track parcels
- Display records
- Save/load data using a text file
- Handle invalid parcel IDs with a custom exception

## OOP concepts covered
1. Encapsulation: private fields + getters/setters
2. Constructors: default and parameterized constructors
3. Inheritance: Customer and DeliveryAgent extend Person
4. Abstraction: Person is an abstract class
5. Method overriding: displayRole()
6. Runtime polymorphism: Person reference can hold Customer/DeliveryAgent
7. Method overloading: Parcel.calculateCharge() has multiple parameter lists
8. Interface: Parcel implements Chargeable
9. Collections: ArrayList for customers, agents and parcels
10. Exception handling: try/catch + ParcelNotFoundException
11. File handling: FileManager saves/loads courier_data.txt
12. Composition: Customer/Parcel contain Address; Parcel contains Tracking and Payment

## How to run
1. Open terminal/command prompt in this folder.
2. Compile:
   javac *.java
3. Run:
   java Main

The first run creates two sample delivery agents automatically so the demonstration is easier.

## Simple charge rule
Normal delivery = max(Rs. 50, weight x Rs. 50)
Express delivery = normal charge + Rs. 50

This is a project rule for demonstration, not a real courier company's tariff.
