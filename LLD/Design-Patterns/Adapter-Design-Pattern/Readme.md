
# Adapter Design Pattern

## 1. What is the Adapter Pattern?

The **Adapter Design Pattern** is a structural design pattern that allows two incompatible interfaces to work together.

It acts as a bridge between an existing class and the client that expects a different interface.

**Real-world analogy:** A mobile charger adapter allows a charger with one type of plug to work with a different type of electrical socket.

**Common real-world software examples:**
- Integrating a third-party payment gateway into an existing payment system.
- Using an old legacy API with a newly designed application.
- Connecting different logging libraries through a common interface.

---

## 2. Problem Without Adapter Pattern

Imagine our application expects every payment service to implement the `PaymentProcessor` interface.

However, an existing third-party payment gateway has its own method called `makePayment()` instead of `pay()`.

We cannot directly use it where `PaymentProcessor` is expected.

### Java Code (Without Adapter)

```java
// Interface expected by our application
interface PaymentProcessor {
    void pay(double amount);
}

// Existing third-party class
class ThirdPartyPayment {
    public void makePayment(double amount) {
        System.out.println("Processing payment of ₹" + amount);
    }
}

// Client
public class Main {
    public static void main(String[] args) {

        PaymentProcessor processor = new ThirdPartyPayment();
        processor.pay(500);
    }
}
```

**Problem:** This code won't compile because `ThirdPartyPayment` does not implement `PaymentProcessor`.

We could modify the third-party class, but:
- We may not have access to its source code.
- Modifying external or legacy code can be risky.
- The third-party class may be used by other applications.

We need a way to make both interfaces compatible without modifying the existing class.

---

## 3. Solution Using Adapter Pattern

We introduce an **Adapter** that implements the interface expected by our application and internally calls the existing third-party class.

### Participants

1. **Target:** Interface expected by the client (`PaymentProcessor`).
2. **Adaptee:** Existing incompatible class (`ThirdPartyPayment`).
3. **Adapter:** Converts the Target interface calls into Adaptee method calls (`PaymentAdapter`).
4. **Client:** Uses the Target interface without knowing the underlying implementation (`Main`).

### Java Code (With Adapter)

```java
// Target interface
interface PaymentProcessor {
    void pay(double amount);
}

// Adaptee: Existing third-party class
class ThirdPartyPayment {
    public void makePayment(double amount) {
        System.out.println("Processing payment of ₹" + amount);
    }
}

// Adapter
class PaymentAdapter implements PaymentProcessor {

    private ThirdPartyPayment thirdPartyPayment;

    public PaymentAdapter(ThirdPartyPayment payment) {
        this.thirdPartyPayment = payment;
    }

    @Override
    public void pay(double amount) {
        thirdPartyPayment.makePayment(amount);
    }
}

// Client
public class Main {
    public static void main(String[] args) {

        PaymentProcessor processor =
            new PaymentAdapter(new ThirdPartyPayment());

        processor.pay(500);
    }
}
```

### Output

```text
Processing payment of ₹500.0
```

### How Does It Work?

1. The client expects a `PaymentProcessor`.
2. `PaymentAdapter` implements that expected interface.
3. The client calls `pay(500)`.
4. The adapter translates that call into `makePayment(500)`.
5. The existing third-party class processes the payment.

**Key idea:** The Adapter converts one interface into another without modifying the existing class.

---

## 4. UML Diagram

```mermaid
classDiagram
    class PaymentProcessor {
        <<interface>>
        +pay(amount)
    }

    class ThirdPartyPayment {
        +makePayment(amount)
    }

    class PaymentAdapter {
        -ThirdPartyPayment payment
        +pay(amount)
    }

    class Main {
        +main()
    }

    PaymentProcessor <|.. PaymentAdapter
    PaymentAdapter --> ThirdPartyPayment
    Main --> PaymentProcessor
```

---

## 5. When Should We Use Adapter Pattern?

Use it when:

- You want to integrate a third-party library with an incompatible interface.
- You need to reuse legacy code without modifying it.
- Two systems have different interfaces but need to communicate.
- You want the client to work with a consistent interface regardless of the underlying implementation.

---

## 6. Important Interview Points

- **Category:** Structural Design Pattern.
- Adapter makes incompatible interfaces work together.
- It usually uses composition: the adapter contains an instance of the existing class.
- It follows the Open/Closed Principle by allowing integration without modifying existing classes.
- The client interacts with the Target interface, not directly with the Adaptee.

### Object Adapter vs Class Adapter

| Object Adapter | Class Adapter |
|---|---|
| Uses composition | Uses inheritance |
| Wraps an existing object | Inherits from the Adaptee |
| More flexible | Depends on inheritance support |
| Commonly used in Java | Multiple inheritance limitations make it less common in Java |

**Remember:** Adapter changes how an existing class is accessed; it does not change the underlying functionality of that class.

---

## 7. Adapter vs Decorator

| Adapter | Decorator |
|---|---|
| Converts one interface into another | Adds additional responsibilities or behavior |
| Focuses on compatibility | Focuses on extending behavior |
| Makes incompatible classes work together | Enhances an existing object's functionality |

**One-line interview answer:**

The Adapter Pattern is a structural design pattern that converts the interface of an existing class into an interface expected by the client, allowing incompatible classes to work together without modifying their original implementation.
