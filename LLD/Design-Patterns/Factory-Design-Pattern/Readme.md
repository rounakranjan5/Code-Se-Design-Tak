
# Factory Method Design Pattern

## 1. What is the Factory Method Pattern?

The **Factory Method Design Pattern** is a creational design pattern that defines an interface for creating objects but allows subclasses to decide which concrete object to instantiate.

In simple words, instead of creating objects directly using `new` inside the client, we delegate object creation to a factory method.

**Real-world analogy:**

Imagine a notification system:
- Email notification sends messages through email.
- SMS notification sends messages through SMS.
- Push notification sends messages through mobile applications.

The client requests a notification without needing to know how the specific notification object is created.

**Common software examples:**
- Notification systems (Email, SMS, Push).
- Payment processing systems.
- Database connection providers.
- Document creation systems (PDF, Word, Excel).

---

## 2. Problem Without Factory Pattern

Imagine we are developing a notification system that supports Email and SMS notifications.

The client directly creates the required objects using `new`.

### Java Code (Without Factory)

```java
interface Notification {
    void send();
}

class EmailNotification implements Notification {
    public void send() {
        System.out.println("Sending Email");
    }
}

class SMSNotification implements Notification {
    public void send() {
        System.out.println("Sending SMS");
    }
}

public class Main {
    public static void main(String[] args) {

        String type = "EMAIL";

        Notification notification;

        if (type.equals("EMAIL")) {
            notification = new EmailNotification();
        }
        else if (type.equals("SMS")) {
            notification = new SMSNotification();
        }
        else {
            throw new IllegalArgumentException("Invalid type");
        }

        notification.send();
    }
}
```

### Problems

- The client is responsible for object creation.
- The client needs to know about concrete implementation classes.
- Adding new notification types requires modifying the object creation logic.
- Object creation logic may get duplicated across multiple clients.
- The client becomes tightly coupled to concrete classes.

We need to separate object creation from the client.

---

## 3. Solution Using Factory Method Pattern

We introduce a factory method that delegates object creation to subclasses.

The client works with an abstract creator and does not directly instantiate concrete products.

### Participants

1. **Product:** Defines the common interface for objects being created (`Notification`).
2. **Concrete Products:** Implement the Product interface (`EmailNotification`, `SMSNotification`).
3. **Creator:** Declares the factory method that returns a Product (`NotificationFactory`).
4. **Concrete Creators:** Override the factory method to create specific products (`EmailFactory`, `SMSFactory`).
5. **Client:** Uses the Creator and Product abstractions without depending on concrete implementations (`Main`).

### Java Code (With Factory Method)

```java
// Product
interface Notification {
    void send();
}

// Concrete Product 1
class EmailNotification implements Notification {
    @Override
    public void send() {
        System.out.println("Sending Email");
    }
}

// Concrete Product 2
class SMSNotification implements Notification {
    @Override
    public void send() {
        System.out.println("Sending SMS");
    }
}

// Creator
abstract class NotificationFactory {

    // Factory Method
    public abstract Notification createNotification();

    public void notifyUser() {
        Notification notification = createNotification();
        notification.send();
    }
}

// Concrete Creator 1
class EmailFactory extends NotificationFactory {

    @Override
    public Notification createNotification() {
        return new EmailNotification();
    }
}

// Concrete Creator 2
class SMSFactory extends NotificationFactory {

    @Override
    public Notification createNotification() {
        return new SMSNotification();
    }
}

// Client
public class Main {
    public static void main(String[] args) {

        NotificationFactory factory = new EmailFactory();
        factory.notifyUser();

        factory = new SMSFactory();
        factory.notifyUser();
    }
}
```

### Output

```text
Sending Email
Sending SMS
```

### How Does It Work?

1. The client chooses the required factory (`EmailFactory` or `SMSFactory`).
2. Each factory implements the `createNotification()` method.
3. The factory method creates and returns the appropriate concrete notification.
4. The creator's `notifyUser()` method uses the returned object through the `Notification` interface.
5. The client does not need to know the concrete notification creation details.

**Key idea:** Subclasses decide which concrete product gets created, while the client works with abstractions.

---

## 4. UML Diagram

```mermaid
classDiagram
    class Notification {
        <<interface>>
        +send()
    }

    class EmailNotification {
        +send()
    }

    class SMSNotification {
        +send()
    }

    class NotificationFactory {
        <<abstract>>
        +createNotification() Notification
        +notifyUser()
    }

    class EmailFactory {
        +createNotification() Notification
    }

    class SMSFactory {
        +createNotification() Notification
    }

    Notification <|.. EmailNotification
    Notification <|.. SMSNotification
    NotificationFactory <|-- EmailFactory
    NotificationFactory <|-- SMSFactory
    NotificationFactory ..> Notification : creates
    Main --> NotificationFactory
```

---

## 5. When Should We Use Factory Method Pattern?

Use it when:

- The exact type of object to create depends on the context.
- You want to delegate object creation to subclasses.
- You want to avoid coupling clients to concrete product classes.
- Object creation logic is becoming complex or duplicated.
- You expect new product types to be added over time.

---

## 6. Important Interview Points

- **Category:** Creational Design Pattern.
- Defines a method for creating objects through an abstraction.
- Subclasses decide which concrete product to instantiate.
- Separates object creation from object usage.
- Follows the Open/Closed Principle when new product types can be introduced through new concrete creators without modifying existing ones.

### Factory Method vs Simple Factory

These two are often confused.

**Simple Factory:**
- A single factory class contains conditional logic to decide which object to create.
- It is a common programming idiom, not one of the original GoF design patterns.

Example:

```java
class NotificationFactory {
    public static Notification create(String type) {
        if (type.equals("EMAIL")) {
            return new EmailNotification();
        }

        if (type.equals("SMS")) {
            return new SMSNotification();
        }

        throw new IllegalArgumentException("Invalid type");
    }
}
```

**Factory Method:**
- Defines a factory method in a Creator abstraction.
- Subclasses override that method to decide which concrete object to create.
- Uses inheritance and polymorphism for object creation.

### Factory Method vs Abstract Factory

| Factory Method | Abstract Factory |
|---|---|
| Creates one type of product through a factory method. | Creates families of related products. |
| Uses inheritance and overriding. | Commonly uses composition and multiple factory methods. |
| Example: Email or SMS notification. | Example: Windows or Mac UI components (Button, Checkbox). |

### Factory vs Builder

| Factory | Builder |
|---|---|
| Focuses on deciding which object to create. | Focuses on constructing an object step by step. |
| Useful when the concrete product type varies. | Useful when an object has many configurable properties. |
| Example: Creating an Email or SMS notification. | Example: Configuring a Computer object. |

---

## 7. One-Line Interview Answer

The Factory Method Pattern is a creational design pattern that defines an interface for creating objects while allowing subclasses to decide which concrete product to instantiate, separating object creation from object usage.
