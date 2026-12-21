
# Bridge Design Pattern

## 1. What is the Bridge Pattern?

The **Bridge Design Pattern** is a structural design pattern that separates an abstraction from its implementation so that both can vary independently.

In simple words, it prevents two different dimensions of a system from becoming tightly coupled.

**Real-world analogy:**

Imagine a remote control that works with different devices, such as a TV or a radio.

Instead of creating separate remote classes for every device, we create:
- An abstraction: Remote Control.
- An implementation: Device (TV, Radio).

The remote can work with different devices without needing a separate remote class for each one.

**Common software examples:**
- Different notification types (Email, SMS) with different delivery mechanisms.
- Different shapes (Circle, Square) with different rendering systems.
- Different platforms (Windows, Linux) with different implementations.

---

## 2. Problem Without Bridge Pattern

Imagine we are developing a notification system.

We have two dimensions:
- Notification type: Basic, Urgent.
- Delivery mechanism: Email, SMS.

A straightforward approach is to create a separate class for every combination.

### Java Code (Without Bridge)

```java
class BasicEmailNotification {
    public void send() {
        System.out.println("Sending basic email notification");
    }
}

class UrgentEmailNotification {
    public void send() {
        System.out.println("Sending urgent email notification");
    }
}

class BasicSMSNotification {
    public void send() {
        System.out.println("Sending basic SMS notification");
    }
}

class UrgentSMSNotification {
    public void send() {
        System.out.println("Sending urgent SMS notification");
    }
}
```

### Problems

- As the number of notification types and delivery mechanisms increases, the number of classes grows.
- We duplicate logic across combinations.
- Adding a new notification type or delivery mechanism requires more combination classes.
- The system becomes difficult to maintain and extend.

For example, with 3 notification types and 4 delivery mechanisms, we may end up creating 12 combination classes.

We need to separate these two dimensions so they can evolve independently.

---

## 3. Solution Using Bridge Pattern

Instead of creating a class for every combination, we divide the system into two independent hierarchies.

1. **Abstraction:** Defines the high-level functionality (`Notification`).
2. **Implementor:** Defines the implementation interface (`NotificationSender`).

The abstraction holds a reference to the implementor and delegates the actual work to it.

### Participants

1. **Abstraction:** Provides the high-level interface (`Notification`).
2. **Refined Abstraction:** Extends the abstraction with specific behavior (`BasicNotification`, `UrgentNotification`).
3. **Implementor:** Defines the implementation interface (`NotificationSender`).
4. **Concrete Implementor:** Provides actual implementations (`EmailSender`, `SMSSender`).
5. **Client:** Creates the required combination and uses the abstraction (`Main`).

### Java Code (With Bridge)

```java
// Implementor
interface NotificationSender {
    void send(String message);
}

// Concrete Implementors
class EmailSender implements NotificationSender {
    @Override
    public void send(String message) {
        System.out.println("Sending Email: " + message);
    }
}

class SMSSender implements NotificationSender {
    @Override
    public void send(String message) {
        System.out.println("Sending SMS: " + message);
    }
}

// Abstraction
abstract class Notification {
    protected NotificationSender sender;

    public Notification(NotificationSender sender) {
        this.sender = sender;
    }

    abstract void notifyUser(String message);
}

// Refined Abstraction
class BasicNotification extends Notification {

    public BasicNotification(NotificationSender sender) {
        super(sender);
    }

    @Override
    public void notifyUser(String message) {
        sender.send(message);
    }
}

class UrgentNotification extends Notification {

    public UrgentNotification(NotificationSender sender) {
        super(sender);
    }

    @Override
    public void notifyUser(String message) {
        sender.send("[URGENT] " + message);
    }
}

// Client
public class Main {
    public static void main(String[] args) {

        Notification basicEmail =
            new BasicNotification(new EmailSender());

        Notification urgentSMS =
            new UrgentNotification(new SMSSender());

        basicEmail.notifyUser("Your order has been placed");
        urgentSMS.notifyUser("Your account needs attention");
    }
}
```

### Output

```text
Sending Email: Your order has been placed
Sending SMS: [URGENT] Your account needs attention
```

### How Does It Work?

1. `Notification` represents the abstraction and holds a reference to `NotificationSender`.
2. `BasicNotification` and `UrgentNotification` extend the abstraction.
3. `EmailSender` and `SMSSender` implement the delivery mechanism.
4. The client combines any notification type with any delivery mechanism.
5. When `notifyUser()` is called, the notification delegates the actual sending operation to the selected sender.

**Key idea:** Notification type and delivery mechanism can change independently without creating a separate class for every combination.

---

## 4. UML Diagram

```mermaid
classDiagram
    class NotificationSender {
        <<interface>>
        +send(message)
    }

    class EmailSender {
        +send(message)
    }

    class SMSSender {
        +send(message)
    }

    class Notification {
        <<abstract>>
        #NotificationSender sender
        +notifyUser(message)
    }

    class BasicNotification {
        +notifyUser(message)
    }

    class UrgentNotification {
        +notifyUser(message)
    }

    NotificationSender <|.. EmailSender
    NotificationSender <|.. SMSSender
    Notification o--> NotificationSender
    Notification <|-- BasicNotification
    Notification <|-- UrgentNotification
```

---

## 5. When Should We Use Bridge Pattern?

Use it when:

- A class has multiple independent dimensions of variation.
- You want abstraction and implementation to evolve independently.
- Inheritance is creating too many combination classes.
- You want to avoid a tightly coupled class hierarchy.
- You need to switch implementations at runtime through composition.

---

## 6. Important Interview Points

- **Category:** Structural Design Pattern.
- Separates abstraction from implementation.
- Uses composition to connect the abstraction with its implementation.
- Both hierarchies can evolve independently.
- Helps avoid class explosion caused by multiple dimensions of inheritance.
- Follows the Open/Closed Principle by allowing new abstractions and implementations to be introduced independently.

### Bridge vs Adapter

| Bridge | Adapter |
|---|---|
| Designed to separate abstraction from implementation. | Designed to make incompatible interfaces work together. |
| Usually planned during system design. | Often introduced when integrating existing or incompatible classes. |
| Both sides can evolve independently. | Converts one interface into another. |

### Bridge vs Strategy

| Bridge | Strategy |
|---|---|
| Separates two independent dimensions of a design. | Encapsulates interchangeable algorithms or behaviors. |
| Focuses on structural flexibility. | Focuses on choosing or switching behavior. |
| Example: Notification type + delivery mechanism. | Example: Payment calculation using different discount algorithms. |

---

## 7. One-Line Interview Answer

The Bridge Pattern is a structural design pattern that decouples an abstraction from its implementation by placing them in separate hierarchies and connecting them through composition, allowing both to vary independently.
