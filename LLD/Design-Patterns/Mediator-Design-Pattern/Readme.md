
# Mediator Design Pattern

## 1. What is Mediator?

Mediator is a **Behavioral Design Pattern** that reduces direct communication between multiple objects by introducing a central object called a Mediator.

Instead of objects communicating directly with each other, they communicate through the Mediator.

**In simple words:** Mediator acts as a central coordinator that manages communication between multiple objects.

## 2. Real-World Example

Consider a group chat application.

- Multiple users participate in a chat room.
- Users send messages to the chat room.
- The chat room decides which users should receive those messages.
- Users don't need to maintain direct connections with every other user.

The chat room acts as the Mediator.

## 3. Problem Without Mediator

Suppose we are building a group chat application.

Each user maintains a list of other users and directly communicates with them.

```java
import java.util.*;

class User {
    private String name;
    private List<User> peers = new ArrayList<>();

    public User(String name) {
        this.name = name;
    }

    public void addPeer(User user) {
        peers.add(user);
    }

    public void send(String message) {
        for (User peer : peers) {
            peer.receive(message, name);
        }
    }

    public void receive(String message, String sender) {
        System.out.println(name + " received from " +
                           sender + ": " + message);
    }
}

public class Main {
    public static void main(String[] args) {

        User rahul = new User("Rahul");
        User aman = new User("Aman");
        User ravi = new User("Ravi");

        rahul.addPeer(aman);
        rahul.addPeer(ravi);

        aman.addPeer(rahul);
        aman.addPeer(ravi);

        ravi.addPeer(rahul);
        ravi.addPeer(aman);

        rahul.send("Hello everyone!");
    }
}
```

### Problems

- Every user maintains references to other users.
- Adding or removing users requires updating multiple relationships.
- Communication logic is spread across different objects.
- Objects become tightly coupled.
- Adding features such as private messages, muting, or message filtering makes the system more complicated.

## 4. Solution Using Mediator

Introduce a central `ChatMediator` that manages communication between users.

Now:
- Users don't communicate directly with one another.
- Every user sends messages through the Mediator.
- The Mediator decides how messages are distributed.

### Java Implementation

```java
import java.util.*;

// Mediator Interface
interface ChatMediator {
    void registerUser(User user);
    void sendMessage(String message, User sender);
    void sendPrivateMessage(String message, User sender, User receiver);
}

// Colleague
class User {
    protected String name;
    protected ChatMediator mediator;

    public User(String name, ChatMediator mediator) {
        this.name = name;
        this.mediator = mediator;
    }

    public void send(String message) {
        mediator.sendMessage(message, this);
    }

    public void sendPrivate(String message, User receiver) {
        mediator.sendPrivateMessage(message, this, receiver);
    }

    public void receive(String message, String sender) {
        System.out.println(name + " received from " +
                           sender + ": " + message);
    }
}

// Concrete Mediator
class ChatRoom implements ChatMediator {

    private List<User> users = new ArrayList<>();

    @Override
    public void registerUser(User user) {
        users.add(user);
    }

    @Override
    public void sendMessage(String message, User sender) {
        for (User user : users) {
            if (user != sender) {
                user.receive(message, sender.name);
            }
        }
    }

    @Override
    public void sendPrivateMessage(
        String message, User sender, User receiver
    ) {
        if (users.contains(receiver)) {
            receiver.receive(message, sender.name);
        }
    }
}

// Client
public class Main {
    public static void main(String[] args) {

        ChatMediator chatRoom = new ChatRoom();

        User rahul = new User("Rahul", chatRoom);
        User aman = new User("Aman", chatRoom);
        User ravi = new User("Ravi", chatRoom);

        chatRoom.registerUser(rahul);
        chatRoom.registerUser(aman);
        chatRoom.registerUser(ravi);

        rahul.send("Hello everyone!");

        aman.sendPrivate("Hi Rahul!", rahul);
    }
}
```

### Output

```text
Aman received from Rahul: Hello everyone!
Ravi received from Rahul: Hello everyone!
Rahul received from Aman: Hi Rahul!
```

## 5. How Does It Work?

1. A `ChatRoom` Mediator is created.
2. Users are created with a reference to the Mediator.
3. Each user registers with the Mediator.
4. When a user sends a message, it delegates the request to the Mediator.
5. The Mediator identifies the intended recipients.
6. The Mediator forwards the message to those users.

**The users only know about the Mediator, not about all the other users.**

## 6. UML Diagram

```mermaid
classDiagram
    class ChatMediator {
        <<interface>>
        +registerUser(User)
        +sendMessage(String, User)
        +sendPrivateMessage(String, User, User)
    }

    class ChatRoom {
        -List~User~ users
        +registerUser(User)
        +sendMessage(String, User)
        +sendPrivateMessage(String, User, User)
    }

    class User {
        -String name
        -ChatMediator mediator
        +send(String)
        +sendPrivate(String, User)
        +receive(String, String)
    }

    ChatMediator <|.. ChatRoom
    User --> ChatMediator : communicates through
    ChatRoom o-- User : coordinates
```

## 7. When to Use Mediator?

Use Mediator when:

- Multiple objects communicate with one another.
- Objects have too many direct dependencies.
- Communication logic is scattered across multiple classes.
- You want to centralize and manage interactions.

**Real-world use cases:**
- Chat room applications.
- Air traffic control systems.
- UI components communicating through a dialog controller.
- Workflow and event coordination systems.
- Meeting scheduling systems.

## 8. Important Interview Points

- Mediator is a Behavioral Design Pattern.
- It centralizes communication between multiple objects.
- Objects communicating through the Mediator are called Colleagues.
- Colleagues don't need direct references to one another.
- It reduces coupling between communicating objects.
- The Mediator can become a God Object if too much logic is placed inside it.

## 9. Mediator vs Observer

| Mediator | Observer |
|---|---|
| Centralizes communication between objects. | Notifies multiple subscribers when an object changes. |
| Mediator coordinates interactions. | Subject publishes events to observers. |
| Focuses on reducing direct dependencies between communicating objects. | Focuses on one-to-many notification. |

## 10. Mediator vs Facade

| Mediator | Facade |
|---|---|
| Coordinates communication between multiple objects. | Provides a simplified interface to a complex subsystem. |
| Objects communicate through the Mediator. | Client communicates through the Facade. |
| Focuses on interaction between objects. | Focuses on simplifying subsystem access. |

## 11. One-Line Interview Answer

Mediator is a behavioral design pattern that reduces direct dependencies between objects by introducing a central object responsible for coordinating their communication.
