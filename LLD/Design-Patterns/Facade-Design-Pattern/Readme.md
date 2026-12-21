
# Facade Design Pattern

## 1. What is the Facade Pattern?

The **Facade Design Pattern** is a structural design pattern that provides a simplified interface to a complex subsystem.

It hides the complexity of multiple classes and provides a single entry point through which clients can interact with the subsystem.

In simple words, instead of making the client interact with multiple classes and understand their internal workflow, we provide one class that handles the interactions.

**Real-world analogy:**

Consider booking a flight through a travel agent.

Behind the scenes, the agent may:
- Check flight availability.
- Process payment.
- Book the ticket.
- Send the confirmation.

Instead of contacting each service individually, you interact with one travel agent.

**Common software examples:**
- Payment processing systems.
- Order placement workflows.
- Banking operations.
- Complex API integrations.
- Spring Boot service layers that coordinate multiple subsystem services.

---

## 2. Problem Without Facade Pattern

Imagine we are developing an order placement system.

To place an order, the client must interact with multiple subsystems:
- Inventory system.
- Payment system.
- Shipping system.

The client needs to understand the sequence and coordinate every operation.

### Java Code (Without Facade)

```java id="e5b8k2"
class Inventory {
    public void checkStock() {
        System.out.println("Checking product availability");
    }
}

class Payment {
    public void makePayment() {
        System.out.println("Processing payment");
    }
}

class Shipping {
    public void shipOrder() {
        System.out.println("Shipping order");
    }
}

public class Main {
    public static void main(String[] args) {

        Inventory inventory = new Inventory();
        Payment payment = new Payment();
        Shipping shipping = new Shipping();

        // Client coordinates all subsystems
        inventory.checkStock();
        payment.makePayment();
        shipping.shipOrder();
    }
}
```

### Problems

- The client directly depends on multiple subsystem classes.
- The client needs to understand the correct sequence of operations.
- If the workflow changes, multiple client classes may need modifications.
- The client becomes tightly coupled to subsystem details.
- Reusing the complete workflow becomes difficult.

We need a single entry point that coordinates these subsystem operations.

---

## 3. Solution Using Facade Pattern

We introduce an `OrderFacade` class that provides a simplified method called `placeOrder()`.

Internally, the facade interacts with the Inventory, Payment, and Shipping subsystems in the required sequence.

The client only needs to call the facade method.

### Participants

1. **Facade:** Provides a simplified interface and coordinates subsystem operations (`OrderFacade`).
2. **Subsystem Classes:** Perform the actual work (`Inventory`, `Payment`, `Shipping`).
3. **Client:** Interacts with the subsystem through the facade (`Main`).

### Java Code (With Facade)

```java id="n1c6rp"
// Subsystem 1
class Inventory {
    public void checkStock() {
        System.out.println("Checking product availability");
    }
}

// Subsystem 2
class Payment {
    public void makePayment() {
        System.out.println("Processing payment");
    }
}

// Subsystem 3
class Shipping {
    public void shipOrder() {
        System.out.println("Shipping order");
    }
}

// Facade
class OrderFacade {

    private Inventory inventory;
    private Payment payment;
    private Shipping shipping;

    public OrderFacade() {
        inventory = new Inventory();
        payment = new Payment();
        shipping = new Shipping();
    }

    public void placeOrder() {

        inventory.checkStock();
        payment.makePayment();
        shipping.shipOrder();

        System.out.println("Order placed successfully");
    }
}

// Client
public class Main {
    public static void main(String[] args) {

        OrderFacade orderFacade = new OrderFacade();

        // Client interacts with only one class
        orderFacade.placeOrder();
    }
}
```

### Output

```text
Checking product availability
Processing payment
Shipping order
Order placed successfully
```

### How Does It Work?

1. The client creates an `OrderFacade` object.
2. The client calls `placeOrder()`.
3. The facade invokes the inventory subsystem to check stock.
4. It then invokes the payment subsystem.
5. Finally, it invokes the shipping subsystem.
6. The client receives a simplified interaction without managing the individual subsystems.

**Key idea:** The Facade provides a simple entry point while the underlying subsystem classes continue performing their individual responsibilities.

---

## 4. UML Diagram

```mermaid id="s5k4jd"
classDiagram
    class OrderFacade {
        -Inventory inventory
        -Payment payment
        -Shipping shipping
        +placeOrder()
    }

    class Inventory {
        +checkStock()
    }

    class Payment {
        +makePayment()
    }

    class Shipping {
        +shipOrder()
    }

    class Main {
        +main()
    }

    OrderFacade --> Inventory
    OrderFacade --> Payment
    OrderFacade --> Shipping
    Main --> OrderFacade
```

---

## 5. When Should We Use Facade Pattern?

Use it when:

- A subsystem contains multiple classes and has a complex workflow.
- You want to provide a simplified interface to clients.
- You want to reduce coupling between clients and subsystem classes.
- Multiple clients need to perform the same sequence of operations.
- You want to hide subsystem implementation details.

---

## 6. Important Interview Points

- **Category:** Structural Design Pattern.
- Provides a simplified interface to a complex subsystem.
- Reduces coupling between clients and subsystem classes.
- Encapsulates subsystem coordination in one place.
- Does not necessarily hide or prevent direct access to subsystem classes.
- Does not replace the subsystem classes; it provides a convenient way to interact with them.

### Does Facade Follow the Single Responsibility Principle?

A facade coordinates a particular subsystem workflow. However, if it starts handling unrelated business logic or accumulating too many responsibilities, it can become a God Object.

Keep the facade focused on simplifying subsystem interactions.

### Facade vs Adapter

| Facade | Adapter |
|---|---|
| Simplifies interaction with a complex subsystem. | Converts one interface into another. |
| Provides a convenient entry point. | Makes incompatible interfaces work together. |
| Usually coordinates multiple classes. | Usually wraps an existing incompatible class. |
| Example: One method to place an order. | Example: Adapting a third-party payment API. |

### Facade vs Mediator

| Facade | Mediator |
|---|---|
| Simplifies access to a subsystem. | Coordinates communication between objects. |
| Client communicates through a simplified interface. | Colleague objects communicate through the mediator. |
| Focuses on simplifying subsystem usage. | Focuses on reducing dependencies between interacting objects. |
| Example: Order placement facade. | Example: Chat room coordinating users. |

### Facade vs Proxy

| Facade | Proxy |
|---|---|
| Simplifies access to a subsystem. | Controls access to another object. |
| Provides a higher-level interface. | Usually preserves the interface of the object it represents. |
| Example: Order processing facade. | Example: Access control proxy. |

---

## 7. One-Line Interview Answer

The Facade Pattern is a structural design pattern that provides a simplified interface to a complex subsystem by coordinating its underlying classes and hiding unnecessary implementation details from the client.
