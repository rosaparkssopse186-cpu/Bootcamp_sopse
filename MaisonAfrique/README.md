# Maison D’Afrique – A Taste of Cameroon 🇨🇲

## Our Story

Maison D’Afrique, meaning *House of Africa*, was inspired by the richness of African culture, the warmth of hospitality, and the traditions that bring people together through food.

Rooted in the flavors of Cameroon, this concept was created to celebrate the connection between food, culture, and community. From traditional meals and flavorful grilled specialties to refreshing African beverages, Maison D’Afrique represents more than a place to eat  it represents an experience that brings a taste of home to every table.

The idea behind this project was to translate that vision into a functional restaurant Point of Sale (POS) application. Just as every meal can be customized to reflect individual taste, the application was designed to provide customers with a simple and flexible ordering experience.

Through Maison D’Afrique, I wanted to combine my appreciation for Cameroonian cuisine with my growing knowledge of Java programming and object-oriented software development.

**Maison D’Afrique – A Taste of Cameroon. A celebration of culture, flavor, and connection.**

---

## Project Overview

Maison D’Afrique is a Java-based  application designed for a custom Cameroonian restaurant.

The application allows customers to browse food categories, customize meals, select drinks and main sides, manage their orders, review prices, and complete checkout.

This project was developed as part of Capstone 2 to demonstrate object-oriented programming, Java application development, input validation, collections, and file handling.

## Application Features

### 1. Food Ordering

Customers can browse four food categories:

- Traditional Meals
- Street Food
- Grilled & Barbecue
- Soups & Stews

Available meals can be ordered in three sizes:

- Small
- Medium
- Large

### 2. Meal Customization

Customers can personalize their food orders by selecting:

- Regular toppings
- Premium toppings
- Additional proteins
- Condiments and sauces
- Included sides
- Optional African Pear accompaniment with Roasted Corn

The application calculates additional topping costs based on the selected food size.

### 3. Drinks

Customers can select from three African beverages:

- Palm Wine
- Foléré
- Ginger Juice

Each drink is available in Small, Medium, and Large sizes.

### 4. Main Sides

Customers can add the following main sides to their orders:

- White Rice
- Fried Plantains

### 5. Order Management

The application allows customers to:

- Start a new order.
- Add multiple food items and drinks.
- Add main sides.
- View order details.
- Remove individual items.
- Review the order total.
- Cancel an order.
- Confirm or cancel checkout.

### 6. Checkout and Receipt Generation

At checkout, the application displays the order details and calculates the total purchase amount.

Once the customer confirms the order, the application generates a receipt containing:

- Purchase date
- Purchase time
- Ordered items
- Item sizes
- Selected customizations
- Individual prices
- Final order total

Each confirmed transaction is saved as a separate text file in the `receipts` folder.

### 7. Input Validation

The application includes input validation to improve the customer experience and prevent invalid menu selections.

It handles invalid numeric and text entries and uses confirmation prompts for important actions such as cancelling an order and completing checkout.

---

## Technologies Used

- **Java 17** – Primary programming language.
- **IntelliJ IDEA** – Development environment.
- **Maven** – Project management and build tool.
- **Git** – Version control.
- **GitHub** – Source code repository and project collaboration.
- **Java Collections Framework** – Managing menu items and selected toppings.
- **Java File I/O** – Loading topping information and generating receipts.

## Object-Oriented Programming Concepts

This application was designed using object-oriented programming principles.

### Encapsulation

Class fields are declared private, with methods controlling access to the data.

### Inheritance

The `FoodItem`, `Drink`, and `Side` classes inherit from the abstract `MenuItem` class.

### Abstraction

The abstract `MenuItem` class provides a common structure for different types of items that can be added to an order.

### Polymorphism

An `ArrayList<MenuItem>` allows different item types, including food, drinks, and sides, to be stored and processed through their common parent class.

---

## Project Structure

The application is organized into nine main Java classes:

| Class | Responsibility |
|---|---|
| `Main` | Controls application flow and customer interactions. |
| `Menu` | Displays menu options and loads topping information. |
| `Order` | Manages order items and calculates totals. |
| `Receipt` | Generates and saves customer receipts. |
| `MenuItem` | Abstract parent class for menu items. |
| `FoodItem` | Represents customized food orders. |
| `Drink` | Represents drink selections. |
| `Side` | Represents main side selections. |
| `Topping` | Stores topping information and pricing. |
|  Signature meal| Already made signature meals.|

## How to Run the Application

### Prerequisites

- Java Development Kit (JDK) 17 or later.
- IntelliJ IDEA.
- Maven support.

### Running the Application

1. Clone or download the project repository.
2. Open the project in IntelliJ IDEA.
3. Make sure Java 17 is configured as the project SDK.
4. Allow Maven to load and synchronize the project.
5. Navigate to the `src/main/java/org/example/Main.java` file inside the `org.example` package.
6. Run the `Main` class.
7. Follow the terminal prompts to create and manage customer orders.

## Data and Receipt Storage

Topping information is stored in a `toppings.txt` file located in the application's resources folder.

The application loads topping names, premium status, and size-based prices from this file when it starts.

Confirmed customer orders are saved as individual text files in the `receipts` folder.

Receipt filenames use the following date-and-time format:

`yyyyMMdd-HHmmss.txt`

This allows each transaction to be saved separately.

---

## Project Goals and Learning Outcomes

Through this project, I applied the Java programming concepts and development practices I have been learning throughout the bootcamp.

The project provided an opportunity to practice:

- Designing an application using an approved UML class diagram.
- Applying object-oriented programming principles.
- Organizing code into reusable classes.
- Working with inheritance and polymorphism.
- Using ArrayLists to manage application data.
- Reading information from external files.
- Writing transaction receipts to files.
- Validating user input.
- Testing application functionality.
- Managing source code with Git and GitHub.

## Project Information

**Project Name:** Maison D’Afrique – A Taste of Cameroon

**Project Type:** Restaurant Application

**Programming Language:** Java 17

**Development Environment:** IntelliJ IDEA

**Capstone:** Capstone 2

---

*Bringing the taste of Cameroon to every table.* 🇨🇲
## UML Diagram
![UML Diagram](docs/Maison_DAfrique_UML_Clean_Final.png)