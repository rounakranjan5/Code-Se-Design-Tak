
# Singleton Design Pattern

## 1. What is Singleton?

Singleton is a **Creational Design Pattern** that ensures a class has only one instance and provides a global access point to that instance.

**In simple words:** A class creates only one object, and whenever someone requests it, the same object is returned.

## 2. Real-World Example

Consider an application-wide Logger.

- Multiple classes need to write logs.
- Instead of creating a separate Logger object in every class, the application can share one Logger instance.
- All classes use the same instance to write logs.

Here, the Logger is a Singleton.

Other examples:
- Application configuration manager.
- Shared cache manager.
- Centralized logging service.

## 3. Problem Without Singleton

Suppose multiple classes need a Logger.

Without Singleton, each class can create its own Logger instance.

```java
class Logger {

    public Logger() {
        System.out.println("Logger instance created");
    }

    public void log(String message) {
        System.out.println("LOG: " + message);
    }
}

public class Main {
    public static void main(String[] args) {

        Logger logger1 = new Logger();
        Logger logger2 = new Logger();

        logger1.log("Application started");
        logger2.log("User logged in");

        System.out.println(logger1 == logger2);
    }
}
```

### Output

```text
Logger instance created
Logger instance created
LOG: Application started
LOG: User logged in
false
```

### Problems

- Multiple instances of the same service are created.
- Shared state can become inconsistent.
- Resources may be unnecessarily duplicated.
- There is no guarantee that all parts of the application use the same instance.

## 4. Solution Using Singleton

Make the constructor private so that other classes cannot create objects directly.

Provide a static method that returns the single instance.

### Java Implementation – Lazy Initialization

```java
class Logger {

    // Single instance
    private static Logger instance;

    // Private constructor prevents external object creation
    private Logger() {
        System.out.println("Logger instance created");
    }

    // Global access point
    public static Logger getInstance() {

        if (instance == null) {
            instance = new Logger();
        }

        return instance;
    }

    public void log(String message) {
        System.out.println("LOG: " + message);
    }
}

public class Main {
    public static void main(String[] args) {

        Logger logger1 = Logger.getInstance();
        Logger logger2 = Logger.getInstance();

        logger1.log("Application started");
        logger2.log("User logged in");

        System.out.println(logger1 == logger2);
    }
}
```

### Output

```text
Logger instance created
LOG: Application started
LOG: User logged in
true
```

## 5. How Does It Work?

1. The constructor is made private to prevent external object creation.
2. A static variable stores the single instance.
3. `getInstance()` provides a global access point.
4. On the first call, the instance is null, so a new object is created.
5. On subsequent calls, the existing object is returned.

**Result:** Every caller receives the same object instance.

## 6. UML Diagram

```mermaid
classDiagram
    class Logger {
        -static Logger instance
        -Logger()
        +static getInstance() Logger
        +log(String)
    }

    class Main

    Main --> Logger : accesses getInstance()
```

## 7. Types of Singleton Implementation

### A. Eager Initialization

The instance is created when the class is loaded.

```java
class Singleton {

    private static final Singleton INSTANCE = new Singleton();

    private Singleton() {}

    public static Singleton getInstance() {
        return INSTANCE;
    }
}
```

**Advantages:**
- Simple implementation.
- Thread-safe through class initialization.

**Disadvantage:**
- Instance is created even if it is never used.

### B. Lazy Initialization

The instance is created only when requested.

```java
class Singleton {

    private static Singleton instance;

    private Singleton() {}

    public static Singleton getInstance() {
        if (instance == null) {
            instance = new Singleton();
        }

        return instance;
    }
}
```

**Advantage:**
- Instance is created only when needed.

**Disadvantage:**
- Not thread-safe. Multiple threads can create multiple instances simultaneously.

### C. Thread-Safe Singleton – Synchronized Method

Use `synchronized` to ensure only one thread can execute the instance-creation method at a time.

```java
class Singleton {

    private static Singleton instance;

    private Singleton() {}

    public static synchronized Singleton getInstance() {

        if (instance == null) {
            instance = new Singleton();
        }

        return instance;
    }
}
```

**Advantage:**
- Ensures thread-safe lazy initialization.

**Disadvantage:**
- Every call requires synchronization, even after the instance is created.

### D. Double-Checked Locking

Reduces synchronization overhead by checking the instance twice.

```java
class Singleton {

    private static volatile Singleton instance;

    private Singleton() {}

    public static Singleton getInstance() {

        if (instance == null) {

            synchronized (Singleton.class) {

                if (instance == null) {
                    instance = new Singleton();
                }
            }
        }

        return instance;
    }
}
```

**Why two checks?**

1. First check avoids synchronization when the instance already exists.
2. Second check ensures another thread hasn't created the instance while the current thread was waiting for the lock.

**Why `volatile`?**

It ensures visibility of the instance across threads and prevents unsafe instruction reordering during initialization.

### E. Bill Pugh Singleton (Initialization-on-Demand Holder)

Uses a static nested class to create the instance lazily and safely.

```java
class Singleton {

    private Singleton() {}

    private static class Holder {
        private static final Singleton INSTANCE = new Singleton();
    }

    public static Singleton getInstance() {
        return Holder.INSTANCE;
    }
}
```

**Advantages:**
- Lazy initialization.
- Thread-safe through Java class initialization.
- No explicit synchronization required.

**This is a clean and commonly recommended Singleton implementation in Java.**

### F. Enum Singleton

Java Enum provides a simple way to implement a Singleton.

```java
enum Singleton {
    INSTANCE;

    public void log(String message) {
        System.out.println("LOG: " + message);
    }
}

public class Main {
    public static void main(String[] args) {

        Singleton s1 = Singleton.INSTANCE;
        Singleton s2 = Singleton.INSTANCE;

        s1.log("Application started");

        System.out.println(s1 == s2);
    }
}
```

**Advantages:**
- Thread-safe.
- Protects against ordinary serialization-based duplication.
- Provides strong protection against reflection-based instance creation.

## 8. Comparison of Singleton Approaches

| Approach | Lazy? | Thread-safe? |
|---|---|---|
| Eager Initialization | No | Yes |
| Basic Lazy Initialization | Yes | No |
| Synchronized Method | Yes | Yes |
| Double-Checked Locking | Yes | Yes |
| Bill Pugh Holder | Yes | Yes |
| Enum Singleton | On first enum initialization | Yes |

## 9. When to Use Singleton?

Use Singleton when:

- Exactly one shared instance is required within an application scope.
- Multiple components need access to the same service.
- You want centralized management of shared state or resources.

**Real-world use cases:**
- Logger.
- Configuration manager.
- Cache manager.
- Application-wide registry.
- Shared resource manager.

## 10. Important Interview Points

- Singleton is a Creational Design Pattern.
- It ensures only one instance of a class within its intended scope.
- Constructor is private.
- A static access method provides the instance.
- Basic lazy initialization is not thread-safe.
- Eager initialization and Bill Pugh Holder are thread-safe.
- Double-checked locking requires `volatile`.
- Enum Singleton is a strong option when enum-based implementation is suitable.
- Singleton can make unit testing difficult due to global state.
- Singleton can introduce tight coupling if overused.

## 11. Singleton vs Static Class

| Singleton | Static Class / Utility Methods |
|---|---|
| Represents a single object instance. | Provides class-level methods and fields. |
| Can implement interfaces. | Cannot extend a class or implement an interface as a class instance. |
| Can be passed as an object dependency. | Cannot be passed as an instance. |
| Supports instance-based polymorphism. | Does not provide instance-based polymorphism. |

## 12. One-Line Interview Answer

Singleton is a creational design pattern that ensures a class has only one instance and provides a global access point to that instance.
