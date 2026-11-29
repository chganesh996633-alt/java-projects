# Pizza Billing System

## About
The Pizza Billing System is a Java-based console application designed to calculate the total bill based on the type of pizza selected and the additional services chosen by the customer.

The application allows customers to select regular pizza or deluxe pizza, choose between Veg and Non-Veg options, and calculate the final bill by including extra cheese, extra toppings, and takeaway packaging charges.

## Features
- Select Regular Pizza or Deluxe Pizza.
- Choose Veg or Non-Veg pizza.
- Add extra cheese.
- Add extra toppings.
- Add takeaway packaging.
- Automatically calculate the total price.
- Generate a detailed bill showing the selected items and additional charges.

## Pricing Details

| Item | Price |

- Veg Pizza : ₹300 
- Non-Veg Pizza : ₹400 
- Extra Cheese : ₹100 
- Extra Topping : ₹150 
- Takeaway Packaging : ₹20 

## Java Concepts Used
- Classes and Objects
- Constructors
- Inheritance
- `this` keyword
- `super` keyword
- Encapsulation
- Conditional Statements (if-else)
- Methods
- Boolean Variables
- String Handling
- Scanner Class for User Input

## Class Structure

### 1. Main Class
- Accepts customer input.
- Creates Pizza and DeluxePizza objects.
- Calls methods to add additional items.
- Displays the final bill.

### 2. Pizza Class
- Stores pizza price and additional charges.
- Determines the price based on Veg or Non-Veg selection.
- Provides methods to add extra cheese, extra toppings, and takeaway packaging.
- Calculates and displays the final bill.

### 3. DeluxePizza Class
- Inherits properties and methods from the Pizza class.
- Automatically includes extra cheese and extra toppings through its constructor.

## Technologies Used
- Java
- JDK
- IntelliJ IDEA

## How to Run
1. Install the Java Development Kit (JDK).
2. Open the source code in IntelliJ IDEA or VS Code.
3. Compile and run the Main class.
4. Enter your pizza selection and other required inputs.
5. View the generated bill in the console.

## Purpose
The purpose of this program is to understand and implement Object-Oriented Programming concepts in Java by developing a practical billing application.

## Future Improvements
- Add multiple pizza sizes.
- Allow customers to select quantities.
- Add more pizza varieties.
- Improve customer input validation.
- Generate a more detailed billing receipt.
