# Electricity Bill Calculator (Java Swing GUI)

A beginner-friendly Java Swing desktop application built for **CIE-2 Activity-6 (OOP GUI Application)** in S.Y. B.Tech Information Technology.

## Features
- Simple graphical interface built using Java Swing.
- Takes **Customer Name** and **Units Consumed** as input.
- Calculates the total electricity bill based on unit slabs:
  - First 100 units: ₹5 per unit
  - Above 100 units: ₹8 per unit

## OOP Concepts Demonstrated
- **Classes & Objects:** The `Bill` class stores customer details and handles the bill calculation logic.
- **Inheritance:** `ElectricityBillApp` inherits from `javax.swing.JFrame` to create the window.
- **Interfaces & Event Handling:** Implements `ActionListener` and overrides `actionPerformed()` to handle the **Calculate Bill** button click.

## How to Run
1. Compile the Java file:
   ```bash
   javac ElectricityBillApp.java
