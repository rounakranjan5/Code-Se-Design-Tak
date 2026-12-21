
# Observer Design Pattern

## 1. What is Observer?

Observer is a **Behavioral Design Pattern** that establishes a one-to-many dependency between objects.

When one object (Subject) changes its state, all its registered observers are automatically notified.

**In simple words:** When something changes, all interested objects get notified automatically.

## 2. Real-World Example

Consider a YouTube channel.

- A channel uploads a new video.
- Subscribers receive notifications.
- The channel doesn't need to individually manage what each subscriber does after receiving the notification.
- Subscribers can subscribe or unsubscribe at any time.

Here:
- YouTube Channel = Subject
- Subscribers = Observers

## 3. Problem Without Observer

Suppose we have a YouTube channel that needs to notify its subscribers whenever a new video is uploaded.

Without Observer, the channel might directly maintain and notify different subscriber types.

```java
import java.util.*;

class YouTubeChannel {
    private String video;

    private List<String> emailSubscribers = new ArrayList<>();
    private List<String> mobileSubscribers = new ArrayList<>();

    public void uploadVideo(String video) {
        this.video = video;

        // Direct notification logic
        for (String email : emailSubscribers) {
            System.out.println("Email sent to " + email);
        }

        for (String mobile : mobileSubscribers) {
            System.out.println("Mobile notification sent to " + mobile);
        }
    }

    public void addEmailSubscriber(String email) {
        emailSubscribers.add(email);
    }

    public void addMobileSubscriber(String mobile) {
        mobileSubscribers.add(mobile);
    }
}

public class Main {
    public static void main(String[] args) {

        YouTubeChannel channel = new YouTubeChannel();

        channel.addEmailSubscriber("rahul@gmail.com");
        channel.addMobileSubscriber("9876543210");

        channel.uploadVideo("Observer Pattern Explained");
    }
}
```

### Problems

- Subject is tightly coupled to different notification mechanisms.
- Adding a new notification type requires modifying the Subject.
- Notification logic becomes difficult to maintain.
- Subject has to know how every subscriber type works.

## 4. Solution Using Observer

Introduce a common `Observer` interface.

Now:
- Subject maintains a list of observers.
- Observers register themselves with the Subject.
- Whenever the Subject changes, it notifies all registered observers.
- Each observer handles the notification in its own way.

### Java Implementation

```java
import java.util.*;

// Observer Interface
interface Observer {
    void update(String video);
}

// Concrete Observer
class EmailSubscriber implements Observer {

    private String email;

    public EmailSubscriber(String email) {
        this.email = email;
    }

    @Override
    public void update(String video) {
        System.out.println(
            "Email sent to " + email + ": New video - " + video
        );
    }
}

// Concrete Observer
class MobileSubscriber implements Observer {

    private String mobile;

    public MobileSubscriber(String mobile) {
        this.mobile = mobile;
    }

    @Override
    public void update(String video) {
        System.out.println(
            "Mobile notification sent to " + mobile +
            ": New video - " + video
        );
    }
}

// Subject
class YouTubeChannel {

    private List<Observer> observers = new ArrayList<>();
    private String video;

    public void subscribe(Observer observer) {
        observers.add(observer);
    }

    public void unsubscribe(Observer observer) {
        observers.remove(observer);
    }

    public void uploadVideo(String video) {
        this.video = video;
        notifyObservers();
    }

    private void notifyObservers() {
        for (Observer observer : observers) {
            observer.update(video);
        }
    }
}

// Client
public class Main {
    public static void main(String[] args) {

        YouTubeChannel channel = new YouTubeChannel();

        Observer rahul = new EmailSubscriber("rahul@gmail.com");
        Observer aman = new MobileSubscriber("9876543210");

        channel.subscribe(rahul);
        channel.subscribe(aman);

        channel.uploadVideo("Observer Pattern Explained");

        // Subscriber can unsubscribe
        channel.unsubscribe(rahul);

        channel.uploadVideo("Mediator Pattern Explained");
    }
}
```

### Output

```text
Email sent to rahul@gmail.com: New video - Observer Pattern Explained
Mobile notification sent to 9876543210: New video - Observer Pattern Explained
Mobile notification sent to 9876543210: New video - Mediator Pattern Explained
```

## 5. How Does It Work?

1. The Subject maintains a list of registered observers.
2. Observers subscribe themselves to the Subject.
3. When the Subject's state changes, it calls `notifyObservers()`.
4. The Subject iterates through its observers and calls `update()`.
5. Each observer receives the update and performs its own action.
6. Observers can unsubscribe whenever they no longer want notifications.

**The Subject doesn't need to know the internal implementation of its observers.**

## 6. UML Diagram

```mermaid
classDiagram
    class Subject {
        <<interface>>
        +subscribe(Observer)
        +unsubscribe(Observer)
        +notifyObservers()
    }

    class YouTubeChannel {
        -List~Observer~ observers
        -String video
        +uploadVideo(String)
        +notifyObservers()
    }

    class Observer {
        <<interface>>
        +update(String)
    }

    class EmailSubscriber {
        -String email
        +update(String)
    }

    class MobileSubscriber {
        -String mobile
        +update(String)
    }

    Subject <|.. YouTubeChannel
    Observer <|.. EmailSubscriber
    Observer <|.. MobileSubscriber
    YouTubeChannel o-- Observer : maintains
```

## 7. When to Use Observer?

Use Observer when:

- Multiple objects need to be notified about changes in another object.
- You want a one-to-many notification mechanism.
- Subscribers should be able to register and unregister dynamically.
- You want to avoid tightly coupling the Subject to concrete subscribers.

**Real-world use cases:**
- YouTube subscriptions and notifications.
- Stock price updates.
- Event listeners in GUI applications.
- News and notification systems.
- Model-View updates in applications.

## 8. Important Interview Points

- Observer is a Behavioral Design Pattern.
- It establishes a one-to-many relationship.
- Subject maintains a list of observers.
- Observers register and unregister themselves.
- Subject notifies observers when its state changes.
- Observers implement a common interface.
- Observer supports loose coupling between the Subject and its subscribers.
- Synchronous notification can cause performance issues if observers are slow.

### Java's Built-in Observer Mechanism

Java provides event-listener mechanisms that follow the Observer idea.

For example:

```java
button.addActionListener(event -> {
    System.out.println("Button clicked!");
});
```

`ActionListener` acts as the observer, and the button notifies it when an action occurs.

Note: Java's old `java.util.Observer` and `Observable` APIs are deprecated. Modern applications generally use listener interfaces, event systems, or reactive libraries.

## 9. Observer vs Mediator

| Observer | Mediator |
|---|---|
| Notifies registered observers when a subject changes. | Coordinates communication between multiple objects. |
| Follows a one-to-many notification model. | Centralizes interactions between colleagues. |
| Focuses on event notification. | Focuses on communication coordination. |
| Example: YouTube subscribers receiving notifications. | Example: Chat room managing messages between users. |

## 10. One-Line Interview Answer

Observer is a behavioral design pattern that establishes a one-to-many dependency between objects so that when a Subject changes its state, all registered Observers are automatically notified.
