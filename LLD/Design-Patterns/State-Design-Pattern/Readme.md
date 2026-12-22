# State Design Pattern

## 1. What is State?

State is a **Behavioral Design Pattern** that allows an object to change its behavior when its internal state changes.

Instead of handling different states using multiple `if-else` or `switch` statements, each state is encapsulated into a separate class.

**In simple words:** An object behaves differently depending on its current state, and the State Pattern allows it to switch between these behaviors without modifying the main object's code.

## 2. Real-World Example

Consider a Vending Machine that has three states:

- **No Money:** Waiting for payment.
- **Has Money:** Waiting for product selection.
- **Dispensing:** Dispensing the selected product.

Here:

- NoMoneyState = Concrete State
- HasMoneyState = Concrete State
- DispensingState = Concrete State
- VendingMachine = Context

The vending machine behaves differently depending on its current state.

For example, selecting a product without inserting money is not allowed, whereas selecting a product after inserting money moves the machine to the Dispensing state.

## 3. Problem Without State Pattern

Suppose we are implementing a vending machine with three states: No Money, Has Money, and Dispensing.

Without the State Pattern, we might use multiple `if-else` statements to check the current state before performing an operation.

```java
class VendingMachine {

    private String state = "NO_MONEY";

    public void insertMoney() {

        if (state.equals("NO_MONEY")) {
            System.out.println("Money inserted");
            state = "HAS_MONEY";
        }
        else {
            System.out.println("Cannot insert money");
        }
    }

    public void selectProduct() {

        if (state.equals("HAS_MONEY")) {
            System.out.println("Product selected");
            state = "DISPENSING";
        }
        else {
            System.out.println("Insert money first");
        }
    }

    public void dispense() {

        if (state.equals("DISPENSING")) {
            System.out.println("Dispensing product");
            state = "NO_MONEY";
        }
        else {
            System.out.println("Cannot dispense");
        }
    }
}

public class Main {

    public static void main(String[] args) {

        VendingMachine machine = new VendingMachine();

        machine.insertMoney();
        machine.selectProduct();
        machine.dispense();
    }
}
```

### Problems

- Multiple conditional statements handle different states.
- Adding new states requires modifying existing methods.
- State-related logic is tightly coupled inside the VendingMachine class.
- As the number of states and operations increases, the code becomes difficult to maintain.

## 4. Solution Using State Pattern

Introduce a State interface and create separate classes for each state.

The VendingMachine will maintain a reference to its current state and delegate operations to that state.

### Java Implementation

```java
// State Interface
interface State {
    void insertMoney();
    void selectProduct();
    void dispense();
}

// Context
class VendingMachine {

    private State noMoneyState;
    private State hasMoneyState;
    private State dispensingState;

    private State currentState;

    public VendingMachine() {

        noMoneyState = new NoMoneyState(this);
        hasMoneyState = new HasMoneyState(this);
        dispensingState = new DispensingState(this);

        currentState = noMoneyState;
    }

    public void setState(State state) {
        currentState = state;
    }

    public State getNoMoneyState() {
        return noMoneyState;
    }

    public State getHasMoneyState() {
        return hasMoneyState;
    }

    public State getDispensingState() {
        return dispensingState;
    }

    public void insertMoney() {
        currentState.insertMoney();
    }

    public void selectProduct() {
        currentState.selectProduct();
    }

    public void dispense() {
        currentState.dispense();
    }
}

// Concrete State 1
class NoMoneyState implements State {

    private VendingMachine machine;

    public NoMoneyState(VendingMachine machine) {
        this.machine = machine;
    }

    @Override
    public void insertMoney() {
        System.out.println("Money inserted");
        machine.setState(machine.getHasMoneyState());
    }

    @Override
    public void selectProduct() {
        System.out.println("Insert money first");
    }

    @Override
    public void dispense() {
        System.out.println("Insert money first");
    }
}

// Concrete State 2
class HasMoneyState implements State {

    private VendingMachine machine;

    public HasMoneyState(VendingMachine machine) {
        this.machine = machine;
    }

    @Override
    public void insertMoney() {
        System.out.println("Money already inserted");
    }

    @Override
    public void selectProduct() {
        System.out.println("Product selected");
        machine.setState(machine.getDispensingState());
    }

    @Override
    public void dispense() {
        System.out.println("Select a product first");
    }
}

// Concrete State 3
class DispensingState implements State {

    private VendingMachine machine;

    public DispensingState(VendingMachine machine) {
        this.machine = machine;
    }

    @Override
    public void insertMoney() {
        System.out.println("Please wait");
    }

    @Override
    public void selectProduct() {
        System.out.println("Already dispensing");
    }

    @Override
    public void dispense() {
        System.out.println("Dispensing product");
        machine.setState(machine.getNoMoneyState());
    }
}

// Client
public class Main {

    public static void main(String[] args) {

        VendingMachine machine = new VendingMachine();

        machine.insertMoney();
        machine.selectProduct();
        machine.dispense();
    }
}
```

### Output

```text
Money inserted
Product selected
Dispensing product
```

## 5. How Does It Work?

1. VendingMachine acts as the Context and maintains a reference to its current state.
2. Initially, the machine is in the NoMoneyState.
3. When `insertMoney()` is called, NoMoneyState handles the request and changes the state to HasMoneyState.
4. When `selectProduct()` is called, HasMoneyState handles the request and changes the state to DispensingState.
5. When `dispense()` is called, DispensingState dispenses the product and changes the state back to NoMoneyState.
6. Each state handles the same operations differently depending on the current state.

**The client interacts with the VendingMachine without needing to know which state is currently active.**

## 6. UML Diagram

```mermaid
classDiagram
    class State {
        <<interface>>
        +insertMoney()
        +selectProduct()
        +dispense()
    }

    class NoMoneyState {
        -VendingMachine machine
        +insertMoney()
        +selectProduct()
        +dispense()
    }

    class HasMoneyState {
        -VendingMachine machine
        +insertMoney()
        +selectProduct()
        +dispense()
    }

    class DispensingState {
        -VendingMachine machine
        +insertMoney()
        +selectProduct()
        +dispense()
    }

    class VendingMachine {
        -State currentState
        -State noMoneyState
        -State hasMoneyState
        -State dispensingState
        +setState(State)
        +insertMoney()
        +selectProduct()
        +dispense()
    }

    State <|.. NoMoneyState
    State <|.. HasMoneyState
    State <|.. DispensingState

    VendingMachine --> State : maintains current state
    NoMoneyState --> VendingMachine : changes state
    HasMoneyState --> VendingMachine : changes state
    DispensingState --> VendingMachine : changes state
```

## 7. When to Use State?

Use State when:

- An object's behavior depends on its current internal state.
- You have large `if-else` or `switch` statements handling different states.
- State transitions are becoming difficult to manage.
- You want to add new states without adding more conditional logic to the Context.

**Real-world use cases:**

- Media Player: Playing, Paused, Stopped.
- Vending Machine: No Money, Has Money, Dispensing.
- Order Management: Pending, Shipped, Delivered, Cancelled.
- Traffic Light: Red, Yellow, Green.
- ATM: Idle, Card Inserted, PIN Verified, Transaction.

## 8. Important Interview Points

- State is a Behavioral Design Pattern.
- Each state is represented by a separate class.
- The Context maintains a reference to the current state.
- The Context delegates operations to the current state.
- Concrete states can trigger transitions to other states.
- It eliminates complex conditional logic based on the current state.
- Adding a new state generally does not require modifying existing state classes.

## 9. State vs Strategy

| State | Strategy |
|---|---|
| Changes behavior based on the object's current state. | Changes behavior based on the selected algorithm. |
| States can trigger transitions between themselves. | Strategies are generally selected or replaced by the client or Context. |
| Focuses on state-dependent behavior. | Focuses on interchangeable algorithms. |
| Example: Vending Machine (No Money, Has Money, Dispensing). | Example: Payment (UPI, Credit Card, Debit Card). |

## 10. One-Line Interview Answer

State is a behavioral design pattern that encapsulates different states into separate classes and allows an object to change its behavior based on its current state without relying on complex conditional statements.