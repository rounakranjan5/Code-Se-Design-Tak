
# Decorator Design Pattern

## 1. What is the Decorator Pattern?

The **Decorator Design Pattern** is a structural design pattern that allows us to add new responsibilities or behaviors to an object dynamically without modifying its original class.

It works by wrapping an existing object inside another object that implements the same interface.

In simple words, instead of modifying an existing class or creating multiple subclasses, we wrap the object with decorators to extend its functionality.

**Real-world analogy:**

Consider ordering a coffee:
- Start with a basic coffee.
- Add milk.
- Add sugar.
- Add extra cream.

Each addition enhances the original coffee without changing the basic coffee class.

**Common software examples:**
- Java I/O streams (`BufferedInputStream`, `DataInputStream`).
- Adding authentication, logging, and compression to HTTP requests.
- Adding borders, scrollbars, and other UI features.
- Adding toppings or extras to food orders.

---

## 2. Problem Without Decorator Pattern

Imagine we are developing a coffee ordering system.

We have a basic coffee, and customers can add milk or sugar.

A straightforward approach is to create separate classes for every possible combination.

### Java Code (Without Decorator)

```java
class Coffee {
    public double getCost() {
        return 50;
    }
}

class CoffeeWithMilk {
    public double getCost() {
        return 60;
    }
}

class CoffeeWithSugar {
    public double getCost() {
        return 55;
    }
}

class CoffeeWithMilkAndSugar {
    public double getCost() {
        return 65;
    }
}
```

### Problems

- Every new combination requires another class.
- With multiple optional features, the number of combinations grows rapidly.
- Adding a new topping may require creating many additional classes.
- The design becomes difficult to maintain and extend.

For example, with 5 optional toppings, there can be up to \(2^5 = 32\) possible combinations.

We need a way to add responsibilities dynamically instead of creating a class for every combination.

---

## 3. Solution Using Decorator Pattern

We introduce a common component interface.

Both the original object and its decorators implement this interface.

Each decorator:
- Holds a reference to another Component.
- Implements the same Component interface.
- Adds its own behavior before or after delegating to the wrapped object.

### Participants

1. **Component:** Defines the common interface (`Coffee`).
2. **Concrete Component:** The original object whose functionality we want to extend (`BasicCoffee`).
3. **Decorator:** Maintains a reference to another Component and implements the same interface (`CoffeeDecorator`).
4. **Concrete Decorators:** Add specific responsibilities (`MilkDecorator`, `SugarDecorator`).
5. **Client:** Combines the original object with decorators as needed (`Main`).

### Java Code (With Decorator)

```java
// Component
interface Coffee {
    double getCost();
    String getDescription();
}

// Concrete Component
class BasicCoffee implements Coffee {

    @Override
    public double getCost() {
        return 50;
    }

    @Override
    public String getDescription() {
        return "Basic Coffee";
    }
}

// Base Decorator
abstract class CoffeeDecorator implements Coffee {

    protected Coffee coffee;

    public CoffeeDecorator(Coffee coffee) {
        this.coffee = coffee;
    }
}

// Concrete Decorator 1
class MilkDecorator extends CoffeeDecorator {

    public MilkDecorator(Coffee coffee) {
        super(coffee);
    }

    @Override
    public double getCost() {
        return coffee.getCost() + 10;
    }

    @Override
    public String getDescription() {
        return coffee.getDescription() + ", Milk";
    }
}

// Concrete Decorator 2
class SugarDecorator extends CoffeeDecorator {

    public SugarDecorator(Coffee coffee) {
        super(coffee);
    }

    @Override
    public double getCost() {
        return coffee.getCost() + 5;
    }

    @Override
    public String getDescription() {
        return coffee.getDescription() + ", Sugar";
    }
}

// Client
public class Main {
    public static void main(String[] args) {

        Coffee coffee = new BasicCoffee();

        // Add milk
        coffee = new MilkDecorator(coffee);

        // Add sugar
        coffee = new SugarDecorator(coffee);

        System.out.println(coffee.getDescription());
        System.out.println("Total cost: ₹" + coffee.getCost());
    }
}
```

### Output

```text
Basic Coffee, Milk, Sugar
Total cost: ₹65.0
```

### How Does It Work?

1. The client creates a `BasicCoffee` object.
2. It wraps the coffee inside a `MilkDecorator`.
3. The milk decorator adds its cost and description while delegating to the wrapped coffee.
4. The resulting object is wrapped inside a `SugarDecorator`.
5. The sugar decorator adds its own cost and description.
6. The client calls methods through the same `Coffee` interface.

The calls are delegated from the outermost decorator inward:

`SugarDecorator → MilkDecorator → BasicCoffee`

**Key idea:** Each decorator wraps an object of the same interface and adds its own functionality while preserving the original object's interface.

---

## 4. UML Diagram

```mermaid
classDiagram
    class Coffee {
        <<interface>>
        +getCost() double
        +getDescription() String
    }

    class BasicCoffee {
        +getCost() double
        +getDescription() String
    }

    class CoffeeDecorator {
        <<abstract>>
        #Coffee coffee
    }

    class MilkDecorator {
        +getCost() double
        +getDescription() String
    }

    class SugarDecorator {
        +getCost() double
        +getDescription() String
    }

    Coffee <|.. BasicCoffee
    Coffee <|.. CoffeeDecorator
    CoffeeDecorator o--> Coffee : wraps
    CoffeeDecorator <|-- MilkDecorator
    CoffeeDecorator <|-- SugarDecorator
```

---

## 5. When Should We Use Decorator Pattern?

Use it when:

- You want to add functionality to an object dynamically.
- You want to avoid creating subclasses for every possible feature combination.
- You need to extend behavior without modifying the original class.
- You want to combine multiple optional responsibilities.
- Inheritance alone is becoming difficult to manage.

---

## 6. Important Interview Points

- **Category:** Structural Design Pattern.
- Adds responsibilities dynamically through object composition.
- Both the original component and decorators implement the same interface.
- Decorators wrap other Component objects.
- Multiple decorators can be combined and nested.
- Supports the Open/Closed Principle by extending functionality without modifying existing classes.

### Why Not Just Use Inheritance?

Inheritance adds behavior through fixed class hierarchies.

Decorator allows behavior to be combined dynamically at runtime.

For example, instead of creating:
- CoffeeWithMilk
- CoffeeWithSugar
- CoffeeWithMilkAndSugar

We can independently wrap a coffee with Milk and Sugar decorators in whichever combination is required.

### Decorator vs Adapter

| Decorator | Adapter |
|---|---|
| Adds new responsibilities to an object. | Converts one interface into another. |
| Maintains the original interface. | Exposes the interface expected by the client. |
| Focuses on extending functionality. | Focuses on compatibility. |
| Example: Adding milk to coffee. | Example: Making an incompatible payment API work with our application. |

### Decorator vs Proxy

| Decorator | Proxy |
|---|---|
| Adds or enhances functionality. | Controls access to an object. |
| Focuses on extending behavior. | Focuses on access, security, caching, or lazy initialization. |
| Example: Adding logging or compression. | Example: A proxy that checks authorization before accessing an object. |

### Real Java Example

Java I/O uses the Decorator Pattern.

```java
InputStream input =
    new BufferedInputStream(
        new FileInputStream("data.txt")
    );
```

- `FileInputStream` reads data from a file.
- `BufferedInputStream` wraps it and adds buffering functionality.
- Both use the `InputStream` abstraction.

This allows additional functionality to be layered around an existing stream.

---

## 7. One-Line Interview Answer

The Decorator Pattern is a structural design pattern that dynamically adds responsibilities to an object by wrapping it with decorator objects that implement the same interface, avoiding the need for excessive subclasses.
