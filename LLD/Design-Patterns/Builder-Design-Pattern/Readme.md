
# Builder Design Pattern

## 1. What is the Builder Pattern?

The **Builder Design Pattern** is a creational design pattern used to construct complex objects step by step.

It separates the construction of an object from its final representation, allowing the same construction process to create different configurations.

In simple words, instead of passing many parameters through a constructor, we build an object by setting only the properties we need.

**Real-world analogy:**

Consider ordering a pizza. You choose the size, crust, toppings, and cheese separately. Once your choices are complete, the pizza is prepared.

**Common software examples:**
- Creating user profiles with optional details.
- Configuring HTTP requests.
- Building complex database queries.
- Creating objects with many optional fields.

---

## 2. Problem Without Builder Pattern

Imagine we have a `Computer` class with several properties.

Some properties are mandatory, while others are optional.

### Java Code (Without Builder)

```java
class Computer {
    private String CPU;
    private String RAM;
    private String storage;
    private String graphicsCard;
    private boolean bluetooth;

    public Computer(String CPU, String RAM, String storage,
                    String graphicsCard, boolean bluetooth) {
        this.CPU = CPU;
        this.RAM = RAM;
        this.storage = storage;
        this.graphicsCard = graphicsCard;
        this.bluetooth = bluetooth;
    }
}

public class Main {
    public static void main(String[] args) {

        Computer computer = new Computer(
            "Intel i7",
            "16GB",
            "1TB SSD",
            "NVIDIA RTX",
            true
        );
    }
}
```

### Problems

- The constructor becomes difficult to read when there are many parameters.
- The client must remember the correct order of arguments.
- Optional parameters make object creation awkward.
- Constructor overloading can lead to too many constructors.
- Adding new properties may require changing multiple constructors.

One alternative is to use setters, but this can expose partially constructed objects and make it harder to enforce object validity.

We need a cleaner way to construct objects.

---

## 3. Solution Using Builder Pattern

Instead of passing all values through a constructor, we introduce a separate `Builder` class.

The client sets the required properties step by step and finally calls `build()` to create the object.

### Participants

1. **Product:** The complex object being created (`Computer`).
2. **Builder:** Defines the steps or methods required to construct the object (`ComputerBuilder`).
3. **Concrete Builder:** Implements the construction steps and creates the product. In this example, `ComputerBuilder` serves as both the Builder and Concrete Builder.
4. **Client:** Uses the builder to configure and create the object (`Main`).

### Java Code (With Builder)

```java
// Product
class Computer {
    private final String CPU;
    private final String RAM;
    private final String storage;
    private final String graphicsCard;
    private final boolean bluetooth;

    public Computer(ComputerBuilder builder) {
        this.CPU = builder.CPU;
        this.RAM = builder.RAM;
        this.storage = builder.storage;
        this.graphicsCard = builder.graphicsCard;
        this.bluetooth = builder.bluetooth;
    }

    public void showSpecs() {
        System.out.println("CPU: " + CPU);
        System.out.println("RAM: " + RAM);
        System.out.println("Storage: " + storage);
        System.out.println("Graphics: " + graphicsCard);
        System.out.println("Bluetooth: " + bluetooth);
    }
}

// Builder
class ComputerBuilder {
    String CPU;
    String RAM;
    String storage;
    String graphicsCard;
    boolean bluetooth;

    public ComputerBuilder(String CPU, String RAM) {
        this.CPU = CPU;
        this.RAM = RAM;
    }

    public ComputerBuilder storage(String storage) {
        this.storage = storage;
        return this;
    }

    public ComputerBuilder graphicsCard(String graphicsCard) {
        this.graphicsCard = graphicsCard;
        return this;
    }

    public ComputerBuilder bluetooth(boolean bluetooth) {
        this.bluetooth = bluetooth;
        return this;
    }

    public Computer build() {
        return new Computer(this);
    }
}

// Client
public class Main {
    public static void main(String[] args) {

        Computer computer = new ComputerBuilder("Intel i7", "16GB")
                .storage("1TB SSD")
                .graphicsCard("NVIDIA RTX")
                .bluetooth(true)
                .build();

        computer.showSpecs();
    }
}
```

### Output

```text
CPU: Intel i7
RAM: 16GB
Storage: 1TB SSD
Graphics: NVIDIA RTX
Bluetooth: true
```

### How Does It Work?

1. The client creates a `ComputerBuilder` by providing mandatory fields (`CPU` and `RAM`).
2. It configures optional fields using methods such as `storage()` and `graphicsCard()`.
3. Each configuration method returns `this`, allowing method chaining.
4. The client calls `build()` when configuration is complete.
5. The builder passes its configured values to the `Computer` constructor.
6. The final `Computer` object is created with immutable fields.

**Key idea:** The Builder Pattern separates object construction from the object itself and makes complex object creation readable and flexible.

---

## 4. UML Diagram

```mermaid
classDiagram
    class Computer {
        -String CPU
        -String RAM
        -String storage
        -String graphicsCard
        -boolean bluetooth
        +Computer(ComputerBuilder)
        +showSpecs()
    }

    class ComputerBuilder {
        +String CPU
        +String RAM
        +String storage
        +String graphicsCard
        +boolean bluetooth
        +storage(String)
        +graphicsCard(String)
        +bluetooth(boolean)
        +build() Computer
    }

    ComputerBuilder ..> Computer : creates
    Main --> ComputerBuilder : uses
```

---

## 5. When Should We Use Builder Pattern?

Use it when:

- An object has many fields, especially optional fields.
- Constructors become difficult to read because of many parameters.
- You want to avoid excessive constructor overloading.
- You want to create immutable objects with a clean construction process.
- Different configurations of the same object need to be created.

---

## 6. Important Interview Points

- **Category:** Creational Design Pattern.
- Builds complex objects step by step.
- Supports method chaining by returning `this` from builder methods.
- Helps avoid telescoping constructors (many overloaded constructors with different parameter combinations).
- Can enforce mandatory fields through the builder constructor.
- Can help create immutable objects by keeping product fields `final` and avoiding setters.

### Is a Director Always Required?

No.

In the example above, the client directly uses `ComputerBuilder`.

In the classic GoF Builder Pattern, a **Director** is an optional participant that controls the construction sequence.

For example, a Director could provide predefined configurations such as:
- Gaming Computer
- Office Computer

The Director calls builder methods in a particular sequence and returns the completed product.

### Builder vs Factory

| Builder | Factory |
|---|---|
| Focuses on constructing a complex object step by step. | Focuses on deciding which object or implementation to create. |
| Useful when an object has many configurable properties. | Useful when object creation depends on a condition or type. |
| Example: Configuring a computer. | Example: Creating an Email or SMS notification. |

### Builder vs Prototype

| Builder | Prototype |
|---|---|
| Creates an object by configuring it step by step. | Creates a new object by copying an existing object. |
| Focuses on controlled construction. | Focuses on object cloning. |

---

## 7. One-Line Interview Answer

The Builder Pattern is a creational design pattern that constructs complex objects step by step, separating the construction process from the final object and making it easier to create different configurations without using large or overloaded constructors.
