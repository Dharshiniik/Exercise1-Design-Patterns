
# Exercise 1 – Software Design Patterns Demos (Java)

This project demonstrates six different software design patterns in Java across Behavioral, Creational, and Structural categories. Each demo is implemented as a standalone console application.

 ## Behavioral Design Patterns

 1. Observer Pattern – Real-Time Stock Market Updates
  File : `Behavioral/ObserverDemo.java`

  Use Case:Traders subscribe to a stock market system to receive real-time stock price updates.  
  Key Concept: One-to-many dependency between `Subject` (StockMarket) and `Observers` (Traders). 

 Run:
 ``` bash
 javac ObserverDemo.java
 java ObserverDemo 
```
```
Output Example:
Stock AAPL updated to $190.5
John received update: AAPL = $190.5
Alice received update: AAPL = $190.5
```

2. Strategy Pattern – In-Game Character AI
File: Behavioral/StrategyDemo.java

Use Case: Game characters can change their behavior (attack, defend, sneak) dynamically.

Key Concept: Encapsulates algorithms (AttackBehavior, DefendBehavior, StealthBehavior) and makes them interchangeable at runtime.

Run:
``` bash
javac StrategyDemo.java
java StrategyDemo
```
```
Output Example:
Character attacks aggressively!
Character defends cautiously!
Character sneaks silently!
```
## Creational Design Patterns

3. Factory Method Pattern – Digital Content Order Fulfillment

File: Creational/FactoryDemo.java

Use Case: Orders different types of digital products (Ebooks, Videos) without knowing concrete classes.

Key Concept: ProductFactory creates the appropriate product based on client request.

Run:
``` bash
javac FactoryDemo.java
java FactoryDemo
```
```
Output Example:
Delivering Ebook: Java Basics.pdf
Delivering Video: Design Patterns.mp4
```
4. Builder Pattern – Multi-Step Financial Report

File: Creational/BuilderDemo.java

Use Case: Builds complex financial reports step by step with optional components.

Key Concept: Separates construction from representation; allows flexible report creation.

Run:
``` bash
javac BuilderDemo.java
java BuilderDemo
```
```
Output Example:
Report includes:
- Financial Report Header
- Revenue Chart
- Detailed Transactions Table
- Report Footer Notes
```

## Structural Design Patterns

5. Decorator Pattern – Layered Logging & Monitoring

File: Structural/DecoratorDemo.java

Use Case: Adds logging and monitoring dynamically to the payment processor.

Key Concept: Extends functionality without modifying the core class.

Run:
``` bash
javac DecoratorDemo.java
java DecoratorDemo
```
```
Output Example:
[LOG] Payment request for $150.0
Processing payment of $150.0
[MONITOR] Payment took 0 ms
```

6. Proxy Pattern – User Authentication & Caching

File: Structural/ProxyDemo.java

Use Case: Controls access to a financial report service and caches previous results.

Key Concept: Proxy controls access, adds caching, and performs authentication.

Run:
```bash
javac ProxyDemo.java
java ProxyDemo
```

Output Example:
```
Fetching report from Real Service...
Financial Report Data
Returning cached report...
Financial Report Data
Access Denied: User not authenticated.
```

📂 Folder Structure
Exercise1/
 ├─ Behavioral/
 │   ├─ ObserverDemo.java
 │   └─ StrategyDemo.java
 ├─ Creational/
 │   ├─ FactoryDemo.java
 │   └─ BuilderDemo.java
 └─ Structural/
     ├─ DecoratorDemo.java
     └─ ProxyDemo.java
