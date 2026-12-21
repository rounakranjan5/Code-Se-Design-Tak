
# Chain of Responsibility Design Pattern

## 1. What is the Chain of Responsibility Pattern?

The **Chain of Responsibility Design Pattern** is a behavioral design pattern that passes a request through a chain of handlers.

Each handler gets an opportunity to process the request. If it cannot or should not handle it, the request is passed to the next handler in the chain.

In simple words, instead of one object handling every request, multiple objects get a chance to handle it one by one.

**Real-world analogy:**

Imagine an employee requesting leave:
- Team Lead can approve leave up to 2 days.
- Manager can approve leave up to 5 days.
- Director can approve leave beyond 5 days.

The request moves to the next authority if the current one cannot approve it.

**Common software examples:**
- Logging frameworks (INFO, DEBUG, ERROR handlers).
- Authentication and authorization middleware.
- Customer support escalation systems.
- Request validation pipelines.
- Exception handling.

---

## 2. Problem Without Chain of Responsibility

Imagine we have a leave approval system with different approval levels.

A straightforward approach is to put all approval conditions inside one class.

### Java Code (Without Chain of Responsibility)

```java
class LeaveApprover {

    public void approveLeave(int days) {

        if (days <= 2) {
            System.out.println("Approved by Team Lead");
        }
        else if (days <= 5) {
            System.out.println("Approved by Manager");
        }
        else if (days <= 10) {
            System.out.println("Approved by Director");
        }
        else {
            System.out.println("Leave request rejected");
        }
    }
}

public class Main {
    public static void main(String[] args) {

        LeaveApprover approver = new LeaveApprover();

        approver.approveLeave(2);
        approver.approveLeave(5);
        approver.approveLeave(8);
        approver.approveLeave(15);
    }
}
```

### Problems

- One class is responsible for handling all approval levels.
- Adding a new approval level requires modifying the existing class.
- The approval logic becomes difficult to maintain as conditions increase.
- The client is tightly coupled to the complete approval process.
- Different handlers cannot be independently rearranged or reused.

We need to distribute the responsibility among different handlers.

---

## 3. Solution Using Chain of Responsibility

We create separate handler classes, each responsible for handling a particular range of leave requests.

Every handler maintains a reference to the next handler.

If the current handler cannot process the request, it forwards it to the next handler.

### Participants

1. **Handler:** Defines a common interface or abstract class for handling requests and maintaining the next handler (`LeaveHandler`).
2. **Concrete Handlers:** Implement the actual handling logic (`TeamLead`, `Manager`, `Director`).
3. **Client:** Sends a request to the first handler in the chain (`Main`).

### Java Code (With Chain of Responsibility)

```java
// Handler
abstract class LeaveHandler {

    protected LeaveHandler nextHandler;

    public void setNextHandler(LeaveHandler nextHandler) {
        this.nextHandler = nextHandler;
    }

    public abstract void handleLeave(int days);
}

// Concrete Handler 1
class TeamLead extends LeaveHandler {

    @Override
    public void handleLeave(int days) {

        if (days <= 2) {
            System.out.println("Approved by Team Lead");
        }
        else if (nextHandler != null) {
            nextHandler.handleLeave(days);
        }
    }
}

// Concrete Handler 2
class Manager extends LeaveHandler {

    @Override
    public void handleLeave(int days) {

        if (days <= 5) {
            System.out.println("Approved by Manager");
        }
        else if (nextHandler != null) {
            nextHandler.handleLeave(days);
        }
    }
}

// Concrete Handler 3
class Director extends LeaveHandler {

    @Override
    public void handleLeave(int days) {

        if (days <= 10) {
            System.out.println("Approved by Director");
        }
        else {
            System.out.println("Leave request rejected");
        }
    }
}

// Client
public class Main {
    public static void main(String[] args) {

        LeaveHandler teamLead = new TeamLead();
        LeaveHandler manager = new Manager();
        LeaveHandler director = new Director();

        // Building the chain
        teamLead.setNextHandler(manager);
        manager.setNextHandler(director);

        // Sending requests through the first handler
        teamLead.handleLeave(2);
        teamLead.handleLeave(5);
        teamLead.handleLeave(8);
        teamLead.handleLeave(15);
    }
}
```

### Output

```text
Approved by Team Lead
Approved by Manager
Approved by Director
Leave request rejected
```

### How Does It Work?

1. The client creates the handlers.
2. It connects them in sequence: Team Lead → Manager → Director.
3. The client sends the request to the first handler.
4. If the Team Lead cannot approve it, the request moves to the Manager.
5. If the Manager cannot approve it, the request moves to the Director.
6. If no handler can process the request, it is rejected.

**Key idea:** The sender does not need to know which handler will process the request. Each handler decides whether to handle it or pass it forward.

---

## 4. UML Diagram

```mermaid
classDiagram
    class LeaveHandler {
        <<abstract>>
        #LeaveHandler nextHandler
        +setNextHandler(LeaveHandler)
        +handleLeave(int)
    }

    class TeamLead {
        +handleLeave(int)
    }

    class Manager {
        +handleLeave(int)
    }

    class Director {
        +handleLeave(int)
    }

    LeaveHandler <|-- TeamLead
    LeaveHandler <|-- Manager
    LeaveHandler <|-- Director
    LeaveHandler --> LeaveHandler : nextHandler
    Main --> LeaveHandler : sends request
```

---

## 5. When Should We Use Chain of Responsibility?

Use it when:

- Multiple objects can handle the same type of request.
- The handler should be determined dynamically at runtime.
- You want to decouple the sender from the receiver.
- You need a sequence of processing steps or validation checks.
- You want to add, remove, or rearrange handlers without changing the client.

---

## 6. Important Interview Points

- **Category:** Behavioral Design Pattern.
- Passes requests through a sequence of handlers.
- Each handler decides whether to process or forward the request.
- The sender is decoupled from the actual receiver.
- The chain can be configured dynamically.
- A request may be handled by one handler, multiple handlers, or none, depending on the implementation.

### Does Every Request Have to Be Handled?

No.

If no handler can process the request, it may be:
- Rejected.
- Ignored.
- Passed to a default handler.
- Reported as an unhandled request.

This behavior depends on the application's requirements.

### Chain of Responsibility vs Decorator

| Chain of Responsibility | Decorator |
|---|---|
| Passes a request through multiple handlers. | Adds responsibilities or behavior to an object. |
| Each handler decides whether to process or forward the request. | Each decorator wraps another object and can enhance its behavior. |
| Focuses on request handling and delegation. | Focuses on extending functionality. |

### Chain of Responsibility vs Mediator

| Chain of Responsibility | Mediator |
|---|---|
| Passes a request along a chain of handlers. | Centralizes communication between multiple objects. |
| Handlers usually communicate with the next handler. | Colleagues communicate through a mediator. |
| Example: Leave approval escalation. | Example: Chat room coordinating messages between users. |

---

## 7. One-Line Interview Answer

The Chain of Responsibility Pattern is a behavioral design pattern that decouples the sender of a request from its receiver by passing the request through a chain of handlers, where each handler either processes the request or forwards it to the next handler.
