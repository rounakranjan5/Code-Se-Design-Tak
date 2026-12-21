
# Command Design Pattern

## 1. What is the Command Pattern?

The **Command Design Pattern** is a behavioral design pattern that encapsulates a request as an object.

Instead of directly calling a method on an object, we represent the request as a separate command object that knows what action to perform.

In simple words, it converts a method call into an object.

**Real-world analogy:**

Consider a remote control:
- You press the ON button.
- The remote sends a command to the TV.
- The TV performs the requested operation.

The remote does not need to know how the TV internally switches on.

**Common software examples:**
- Undo and redo functionality in text editors.
- Remote control operations.
- Task scheduling and job queues.
- Transaction processing.
- GUI button actions.

---

## 2. Problem Without Command Pattern

Imagine we are developing a remote control for a TV.

The remote directly calls methods on the TV object.

### Java Code (Without Command)

```java
class TV {
    public void turnOn() {
        System.out.println("TV is ON");
    }

    public void turnOff() {
        System.out.println("TV is OFF");
    }
}

class RemoteControl {

    private TV tv;

    public RemoteControl(TV tv) {
        this.tv = tv;
    }

    public void pressOn() {
        tv.turnOn();
    }

    public void pressOff() {
        tv.turnOff();
    }
}

public class Main {
    public static void main(String[] args) {

        TV tv = new TV();
        RemoteControl remote = new RemoteControl(tv);

        remote.pressOn();
        remote.pressOff();
    }
}
```

### Problems

- The remote is tightly coupled to the TV.
- Adding support for another device, such as a fan, requires changing the remote.
- The remote directly knows which methods to call on the receiver.
- It becomes difficult to store, queue, log, or undo operations.

We need a way to separate the object requesting an action from the object performing it.

---

## 3. Solution Using Command Pattern

We introduce a Command interface that represents an operation.

Each concrete command implements that interface and internally calls the appropriate method on its receiver.

The remote only knows about the Command interface, not the actual device.

### Participants

1. **Command:** Defines a common interface for executing an operation (`Command`).
2. **Concrete Command:** Implements the command and connects it to the receiver (`TurnOnCommand`, `TurnOffCommand`).
3. **Receiver:** Performs the actual operation (`TV`).
4. **Invoker:** Triggers the command without knowing its implementation (`RemoteControl`).
5. **Client:** Creates the receiver and commands, then configures the invoker (`Main`).

### Java Code (With Command)

```java
// Command
interface Command {
    void execute();
}

// Receiver
class TV {
    public void turnOn() {
        System.out.println("TV is ON");
    }

    public void turnOff() {
        System.out.println("TV is OFF");
    }
}

// Concrete Command 1
class TurnOnCommand implements Command {

    private TV tv;

    public TurnOnCommand(TV tv) {
        this.tv = tv;
    }

    @Override
    public void execute() {
        tv.turnOn();
    }
}

// Concrete Command 2
class TurnOffCommand implements Command {

    private TV tv;

    public TurnOffCommand(TV tv) {
        this.tv = tv;
    }

    @Override
    public void execute() {
        tv.turnOff();
    }
}

// Invoker
class RemoteControl {

    private Command command;

    public void setCommand(Command command) {
        this.command = command;
    }

    public void pressButton() {
        command.execute();
    }
}

// Client
public class Main {
    public static void main(String[] args) {

        TV tv = new TV();

        Command turnOn = new TurnOnCommand(tv);
        Command turnOff = new TurnOffCommand(tv);

        RemoteControl remote = new RemoteControl();

        remote.setCommand(turnOn);
        remote.pressButton();

        remote.setCommand(turnOff);
        remote.pressButton();
    }
}
```

### Output

```text
TV is ON
TV is OFF
```

### How Does It Work?

1. The client creates the TV receiver.
2. It creates command objects, such as `TurnOnCommand` and `TurnOffCommand`, passing the TV to them.
3. The client assigns a command to the remote control (Invoker).
4. When the button is pressed, the remote calls `execute()`.
5. The concrete command invokes the corresponding operation on the TV.
6. The TV performs the actual operation.

**Key idea:** The Invoker triggers a command without knowing what operation is performed or how it is implemented.

---

## 4. UML Diagram

```mermaid
classDiagram
    class Command {
        <<interface>>
        +execute()
    }

    class TurnOnCommand {
        -TV tv
        +execute()
    }

    class TurnOffCommand {
        -TV tv
        +execute()
    }

    class TV {
        +turnOn()
        +turnOff()
    }

    class RemoteControl {
        -Command command
        +setCommand(Command)
        +pressButton()
    }

    Command <|.. TurnOnCommand
    Command <|.. TurnOffCommand
    TurnOnCommand --> TV
    TurnOffCommand --> TV
    RemoteControl --> Command
    Main --> RemoteControl
```

---

## 5. When Should We Use Command Pattern?

Use it when:

- You want to decouple the object requesting an operation from the object performing it.
- You need to store or queue operations for later execution.
- You want to support undo and redo functionality.
- You need to log or schedule operations.
- You want to parameterize objects with different operations.

---

## 6. Important Interview Points

- **Category:** Behavioral Design Pattern.
- Encapsulates a request as an object.
- Separates the Invoker from the Receiver.
- Commands can be stored, queued, logged, or executed later.
- Supports undo and redo when commands are designed to reverse their operations.
- New commands can be introduced without modifying the Invoker.

### How Does Command Pattern Support Undo?

A command can provide an additional `undo()` method.

For example:
- `TurnOnCommand.execute()` turns the TV on.
- `TurnOnCommand.undo()` turns the TV off.

The application can maintain a history or stack of executed commands and invoke their undo operations in reverse order.

### Command vs Strategy

| Command | Strategy |
|---|---|
| Encapsulates a request or operation as an object. | Encapsulates an interchangeable algorithm. |
| Focuses on separating the requester from the receiver. | Focuses on selecting different ways to perform a task. |
| Can support queuing, logging, and undo. | Usually focuses on choosing an algorithm at runtime. |
| Example: TV ON/OFF command. | Example: Different payment calculation strategies. |

### Command vs Mediator

| Command | Mediator |
|---|---|
| Encapsulates an operation as an object. | Centralizes communication between multiple objects. |
| Focuses on representing and triggering requests. | Focuses on reducing direct dependencies between colleagues. |
| Example: Remote control button action. | Example: Chat room coordinating users. |

---

## 7. One-Line Interview Answer

The Command Pattern is a behavioral design pattern that encapsulates a request as an object, separating the object that invokes an operation from the object that performs it, while enabling features such as queuing, logging, and undo/redo.
