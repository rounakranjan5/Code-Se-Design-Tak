
# Null Object Design Pattern (Behavioral Design Pattern)

## 1. What is the Null Object Design Pattern?

The **Null Object Pattern** provides a default object that implements the expected interface but does nothing when its methods are called.

Instead of returning `null` when an object is unavailable, we return a special object that provides default or harmless behavior.

In simple words:

**Instead of checking whether an object is null everywhere, we provide an object that does nothing.**

### Real-world examples

- Logging system: If logging is disabled, provide a logger that does nothing.
- Notification system: If notifications are unavailable, provide a notification object that performs no action.
- Payment system: If an optional discount is unavailable, provide a default discount object that applies no discount.

---

## 2. Design Problem – Without Null Object Pattern

Imagine we are building a notification system.

A user may or may not have a notification service configured.

If the service is unavailable, we return `null`.

Now, every time we want to send a notification, we must check whether the notification service is null.

### Java Implementation (Without Null Object)

```java
interface Notification {
    void send(String message);
}

class EmailNotification implements Notification {

    public void send(String message) {
        System.out.println("Sending Email: " + message);
    }
}

class User {
    private Notification notification;

    public User(Notification notification) {
        this.notification = notification;
    }

    public void notifyUser(String message) {

        if (notification != null) {
            notification.send(message);
        } else {
            System.out.println("Notification service unavailable");
        }
    }
}

public class Main {
    public static void main(String[] args) {

        User user1 = new User(new EmailNotification());
        User user2 = new User(null);

        user1.notifyUser("Your order is confirmed");
        user2.notifyUser("Your order is confirmed");
    }
}
```

**Output:**

```text
Sending Email: Your order is confirmed
Notification service unavailable
```

### Problems with this approach

1. We need null checks wherever the notification service is used.
2. Repeated null checks make the code unnecessarily verbose.
3. As the application grows, missing null checks can cause `NullPointerException`.
4. The client needs to know whether the notification service exists before using it.

---

## 3. Solution – With Null Object Pattern

Instead of returning `null`, we create a special implementation called `NullNotification`.

It implements the same `Notification` interface but does nothing when its `send()` method is called.

Now, the client can call `send()` without checking for null.

### Participants

**1. Abstract Object – Notification**

Defines the common interface that all notification implementations must follow.

**2. Real Object – EmailNotification**

Performs the actual notification operation.

**3. Null Object – NullNotification**

Implements the same interface but provides harmless default behavior, such as doing nothing.

**4. Client – User**

Uses the Notification interface without worrying about whether it is a real object or a Null Object.

### How does it work?

1. User requests a notification service.
2. If the service is available, we return `EmailNotification`.
3. If the service is unavailable, we return `NullNotification`.
4. Both objects implement the same `Notification` interface.
5. The User calls `send()` without performing any null checks.

---

## 4. Complete Java Implementation (With Null Object)

```java
// ───────────── Notification Interface ─────────────
interface Notification {
    void send(String message);
}

// ───────────── Real Object ─────────────
class EmailNotification implements Notification {

    public void send(String message) {
        System.out.println("Sending Email: " + message);
    }
}

// ───────────── Null Object ─────────────
class NullNotification implements Notification {

    public void send(String message) {
        // Do nothing
    }
}

// ───────────── Client ─────────────
class User {
    private Notification notification;

    public User(Notification notification) {
        this.notification = notification;
    }

    public void notifyUser(String message) {
        notification.send(message);
    }
}

// ───────────── Main ─────────────
public class Main {
    public static void main(String[] args) {

        User user1 = new User(new EmailNotification());
        User user2 = new User(new NullNotification());

        user1.notifyUser("Your order is confirmed");
        user2.notifyUser("Your order is confirmed");
    }
}
```

**Output:**

```text
Sending Email: Your order is confirmed
```

Notice that the second user doesn't generate an error, even though no actual notification is sent.

Also notice that we have completely eliminated the null check from the `User` class.

---

## 5. UML Class Diagram

```mermaid
classDiagram
    class Notification {
        <<interface>>
        +send(String message)
    }

    class EmailNotification {
        +send(String message)
    }

    class NullNotification {
        +send(String message)
    }

    class User {
        -Notification notification
        +notifyUser(String message)
    }

    Notification <|.. EmailNotification
    Notification <|.. NullNotification
    User --> Notification : uses
```

---

## 6. When Should We Use Null Object Pattern?

Use it when:

- An object is optional and its absence should not cause an error.
- You want to eliminate repeated null checks.
- You need a default implementation that performs no action.
- You want clients to interact with objects uniformly without checking their availability.

### Common Use Cases

| Scenario | Null Object |
|---|---|
| Logging | NullLogger |
| Notifications | NullNotification |
| Discount system | NoDiscount |
| Analytics | NullAnalytics |
| Audio system | NullAudioPlayer |

---

## 7. Null Object vs Null Check

| Without Null Object | With Null Object |
|---|---|
| Returns `null` when unavailable. | Returns a special default object. |
| Requires null checks. | Avoids repeated null checks. |
| Client handles object absence. | Null Object handles object absence. |
| Can cause NullPointerException if checks are missed. | Provides safe default behavior if implemented correctly. |

---

## 8. Important Interview Points

1. Null Object is a **Behavioral Design Pattern**.
2. It provides a default implementation instead of returning `null`.
3. The Null Object implements the same interface as the real object.
4. It eliminates repeated null checks in client code.
5. It is particularly useful when doing nothing is a valid behavior.

**Important distinction:** Null Object does not mean that we should eliminate every null check in an application. If an object is mandatory, or its absence represents an actual error, we should handle that situation explicitly rather than silently returning a Null Object.

---

## 9. Final Interview Takeaway

The Null Object Pattern replaces the absence of an object with a harmless object that follows the same interface, allowing client code to work without repeatedly checking for null.
