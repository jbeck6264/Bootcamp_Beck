🌸 Sakura Sushi House POS

Fresh Rolls • Fine Flavors

Project Overview

Sakura Sushi House POS is a Java-based Point of Sale (POS) application designed for a custom sushi restaurant. This application allows customers to build their own sushi orders, customize their meals, add drinks and side dishes, and complete checkout.

The purpose of this project is to demonstrate object-oriented programming, Java fundamentals, application organization, and real-world business logic.

Features

🍣 Custom Sushi Orders

Choose from multiple sushi roll options.

Select different sushi sizes.

Customize sushi with different toppings.

Add extra portions of toppings.

Choose special sushi preparations.

Calculate prices based on customizations.

🥤 Drink Menu

Choose from alcoholic and non-alcoholic beverages.

Select drink sizes.

Verify age eligibility and staff ID verification for alcoholic purchases.

🍱 Side Dishes

Add side dishes to an order.

Automatically calculate side dish prices.

🧾 Checkout & Receipts

View all items in an order.

Review sushi customizations and topping quantities.

Display individual item prices and the order total.

Save completed receipts as text files.

Automatically organize receipts inside the receipts folder.

📂 Past Receipts

View previously saved receipts.

Select a receipt from the list.

Display the contents of a previous transaction.

Technologies Used

Java 17 – Main programming language.

IntelliJ IDEA – Development environment.

Object-Oriented Programming (OOP) – Classes, objects, interfaces, and enums.

ArrayList – Managing order items and toppings.

BigDecimal – Handling monetary calculations.

File Handling – Saving and reading receipts.

Git & GitHub – Version control and project management.

Project Structure

Sakura-Sushi-POS/
│
├── src/
│   └── main/
│       └── java/
│           └── Sakura/
│               ├── POS.java
│               ├── POSApp.java
│               │
│               ├── Model/
│               │   ├── Product.java
│               │   ├── Order.java
│               │   ├── SushiItem.java
│               │   ├── Drink.java
│               │   ├── MainSide.java
│               │   └── Topping.java
│               │
│               ├── Enums/
│               │
│               ├── Services/
│               │   ├── OrderService.java
│               │   ├── PricingService.java
│               │   └── ReceiptService.java
│               │
│               └── UI/
│                   ├── HomeScreen.java
│                   ├── OrderScreen.java
│                   ├── SushiScreen.java
│                   ├── DrinksScreen.java
│                   ├── SideScreen.java
│                   ├── CheckoutScreen.java
│                   ├── ReceiptViewer.java
│                   └── ConsoleColors.java
│
├── receipts/
├── README.md
└── .gitignore

How to Run the Application

Clone or download the project from GitHub.

Open the project in IntelliJ IDEA.

Make sure Java 17 is configured as the project SDK.

Locate POS.java inside the Sakura package.

Run the main() method.

Follow the on-screen menu options to create and manage orders.

Application Navigation

Home Menu

1 – New Order

2 – View Past Receipts

0 – Exit

Order Menu

1 – Add Sushi Item

2 – Add Drink

3 – Add Main Side

4 – Checkout

0 – Cancel Order

What I Learned

Through this project, I developed a better understanding of Java and object-oriented programming. I gained experience working with classes, constructors, inheritance-related concepts, interfaces, enums, collections, and methods.

I also improved my ability to organize a larger application into separate packages, manage calculations using BigDecimal, and work with file handling to save and retrieve receipts.

One of the biggest challenges was connecting all the different parts of the application while keeping the main class organized and easy to understand.

This project helped me grow as a developer by allowing me to take what I learned in class and apply it to a practical application.

Future Improvements

Add a graphical user interface.

Add inventory management.

Add customer information and order history.

Add additional payment options.

Improve receipt searching and filtering.

Sakura Sushi House POS

Fresh Rolls • Fine Flavors 🌸