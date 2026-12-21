
# Strategy Design Pattern

## 1. What is Strategy?

Strategy is a **Behavioral Design Pattern** that defines a family of algorithms, encapsulates each one separately, and makes them interchangeable at runtime.

**In simple words:** Instead of writing multiple algorithms inside a class using if-else conditions, we create separate classes for each algorithm and choose which one to use when needed.

## 2. Real-World Example

Consider a payment application.

A customer can pay using:
- Credit Card
- UPI
- PayPal

All payment methods achieve the same goal, but their implementation differs.

Instead of putting all payment logic inside one class, we create separate payment strategies and select the required one at runtime.

## 3. Problem Without Strategy

Suppose we have a payment system supporting multiple payment methods.

```java
class PaymentService {

    public void pay(String method, double amount) {

        if (method.equals("UPI")) {
            System.out.println("Paying ₹" + amount + " using UPI");
        }
        else if (method.equals("CARD")) {
            System.out.println("Paying ₹" + amount + " using Credit Card");
        }
        else if (method.equals("PAYPAL")) {
            System.out.println("Paying ₹" + amount + " using PayPal");
        }
        else {
            System.out.println("Invalid payment method");
        }
    }
}

public class Main {
    public static void main(String[] args) {

        PaymentService service = new PaymentService();

        service.pay("UPI", 500);
        service.pay("CARD", 1000);
    }
}
```

### Problems

- All payment algorithms are placed inside one class.
- Adding a new payment method requires modifying existing code.
- The class becomes difficult to maintain as conditions increase.
- Payment logic is tightly coupled to the service.
- Testing individual payment algorithms becomes harder.

## 4. Solution Using Strategy

Create a common `PaymentStrategy` interface.

Each payment method implements this interface with its own algorithm.

The `PaymentService` uses a strategy instead of implementing payment logic itself.

### Java Implementation

```java
// Strategy Interface
interface PaymentStrategy {
    void pay(double amount);
}

// Concrete Strategy
class UpiPayment implements PaymentStrategy {

    @Override
    public void pay(double amount) {
        System.out.println("Paying ₹" + amount + " using UPI");
    }
}

// Concrete Strategy
class CardPayment implements PaymentStrategy {

    @Override
    public void pay(double amount) {
        System.out.println("Paying ₹" + amount + " using Credit Card");
    }
}

// Concrete Strategy
class PayPalPayment implements PaymentStrategy {

    @Override
    public void pay(double amount) {
        System.out.println("Paying ₹" + amount + " using PayPal");
    }
}

// Context
class PaymentService {

    private PaymentStrategy strategy;

    public PaymentService(PaymentStrategy strategy) {
        this.strategy = strategy;
    }

    public void setStrategy(PaymentStrategy strategy) {
        this.strategy = strategy;
    }

    public void checkout(double amount) {
        strategy.pay(amount);
    }
}

// Client
public class Main {
    public static void main(String[] args) {

        PaymentService service =
            new PaymentService(new UpiPayment());

        service.checkout(500);

        // Change strategy at runtime
        service.setStrategy(new CardPayment());
        service.checkout(1000);

        service.setStrategy(new PayPalPayment());
        service.checkout(1500);
    }
}
```

### Output

```text
Paying ₹500.0 using UPI
Paying ₹1000.0 using Credit Card
Paying ₹1500.0 using PayPal
```

## 5. How Does It Work?

1. Define a common `PaymentStrategy` interface.
2. Create separate classes implementing different payment algorithms.
3. `PaymentService` (Context) holds a reference to the strategy interface.
4. Client provides the required strategy.
5. When checkout is called, the Context delegates payment execution to the selected strategy.
6. The strategy can be changed at runtime using `setStrategy()`.

**The Context does not need to know how each payment algorithm works. It only knows the common interface.**

## 6. UML Diagram

```mermaid
classDiagram
    class PaymentStrategy {
        <<interface>>
        +pay(double)
    }

    class UpiPayment {
        +pay(double)
    }

    class CardPayment {
        +pay(double)
    }

    class PayPalPayment {
        +pay(double)
    }

    class PaymentService {
        -PaymentStrategy strategy
        +setStrategy(PaymentStrategy)
        +checkout(double)
    }

    PaymentStrategy <|.. UpiPayment
    PaymentStrategy <|.. CardPayment
    PaymentStrategy <|.. PayPalPayment
    PaymentService o--> PaymentStrategy : uses
```

## 7. When to Use Strategy?

Use Strategy when:

- Multiple algorithms perform the same type of operation.
- You want to switch algorithms at runtime.
- A class contains complex if-else or switch statements for selecting behavior.
- You want to add new algorithms without modifying existing Context code.

**Real-world use cases:**
- Payment methods.
- Sorting algorithms.
- Navigation and route calculation.
- Discount calculation.
- Compression algorithms.
- Authentication mechanisms.

## 8. Important Interview Points

- Strategy is a Behavioral Design Pattern.
- It encapsulates a family of interchangeable algorithms.
- Each algorithm is implemented in a separate class.
- Context maintains a reference to the Strategy interface.
- Client chooses which strategy to use.
- Strategies can be changed at runtime.
- It follows the Open/Closed Principle.
- It uses composition instead of inheritance to vary behavior.
- Strategy avoids large conditional statements for selecting algorithms.

## 9. Strategy vs State

| Strategy | State |
|---|---|
| Selects an algorithm to perform an operation. | Changes an object's behavior based on its internal state. |
| Client typically chooses the strategy. | State transitions are often managed by the Context or State objects. |
| Focuses on interchangeable algorithms. | Focuses on state-dependent behavior. |
| Example: Choosing UPI or Card payment. | Example: Order changing from Pending to Shipped. |

## 10. Strategy vs Command

| Strategy | Command |
|---|---|
| Encapsulates an algorithm or behavior. | Encapsulates a request as an object. |
| Focuses on choosing how an operation is performed. | Focuses on representing and executing an operation. |
| Example: Selecting a payment method. | Example: A remote control storing a command to turn on a TV. |

## 11. One-Line Interview Answer

Strategy is a behavioral design pattern that encapsulates a family of interchangeable algorithms and allows the client to select or change the required algorithm at runtime.
