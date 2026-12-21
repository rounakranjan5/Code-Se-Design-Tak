
# Anti-Patterns in Software Design

## 1. What is an Anti-Pattern?

An **Anti-Pattern** is a commonly repeated approach to solving a software problem that may initially appear to be a good solution but eventually leads to poor code quality, increased complexity, performance issues, and maintenance difficulties.

In simple words:

- **Design Pattern:** A proven approach to solving a recurring software design problem.
- **Anti-Pattern:** A commonly repeated approach that introduces problems and makes software difficult to maintain.

### Real-world example

Imagine building an application where you put authentication, payment processing, database operations, and notification logic inside one huge class.

Initially, everything works. But as the application grows:

- The class becomes difficult to maintain.
- Changes in one functionality can affect others.
- Testing becomes difficult.
- Code reusability decreases.

This is an example of the **God Object Anti-Pattern**.

---

## 2. Common Anti-Patterns

### 1. God Object

A God Object is a class that takes responsibility for too many functionalities instead of distributing responsibilities across smaller, focused classes.

**Example:** A single `UserManager` class handles user registration, authentication, payment processing, email notifications, and database operations.

**Why is it bad?**

- Violates the Single Responsibility Principle (SRP).
- Creates tight coupling.
- Becomes difficult to test and maintain.

**Better approach:** Divide responsibilities into separate classes such as `UserService`, `AuthService`, `PaymentService`, and `EmailService`.

### 2. Spaghetti Code

Code with tangled dependencies, confusing control flow, and poor structure, making it difficult to understand and modify.

**Examples:**

- Deeply nested if-else conditions.
- Excessive dependencies between methods.
- Unstructured flow of execution.

**Why is it bad?**

- Difficult to debug.
- Difficult to understand.
- Changes can introduce unexpected bugs.

**Better approach:** Write modular code, use meaningful methods, and maintain clear separation of responsibilities.

### 3. Hardcoding

Hardcoding means directly writing fixed values, configurations, credentials, or business rules inside the source code instead of managing them through appropriate configuration mechanisms.

**Example (Bad):**

```java
class PaymentService {
    public void processPayment() {
        String apiKey = "ABC123XYZ";
        double tax = 18.0;
        int maxRetries = 3;
    }
}
```

**Why is it bad?**

- Changing values requires modifying source code.
- Different environments may require different configurations.
- Sensitive information can accidentally be exposed.
- Makes code less flexible.

**Better approach:** Use configuration files, environment variables, or named constants depending on the type of value.

```java
class PaymentService {
    private static final int MAX_RETRIES = 3;
    private static final double TAX_RATE = 18.0;
}
```

For sensitive credentials, use environment variables or a secrets manager rather than source-code constants.

### 4. Overuse of Getters and Setters

Exposing getters and setters for every field without considering whether external classes actually need access to those fields.

**Example (Bad):**

```java
class BankAccount {
    private double balance;

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }
}
```

Any external class can directly modify the balance:

```java
account.setBalance(-50000);
```

**Why is it bad?**

- Weakens encapsulation.
- Allows invalid object states.
- Exposes internal implementation unnecessarily.
- Encourages external classes to manipulate an object's data instead of asking it to perform an operation.

**Better approach:** Expose meaningful business operations and protect the object's internal state.

```java
class BankAccount {
    private double balance;

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
        }
    }

    public double getBalance() {
        return balance;
    }
}
```

Now, the balance can only be changed through controlled operations.

**Important:** Getters and setters are not inherently bad. The anti-pattern is generating them blindly for every field without considering encapsulation and business rules.

### 5. Constructor Overloading Abuse

Constructor overloading becomes an anti-pattern when a class has too many constructors with different combinations of parameters, making object creation confusing and difficult to maintain.

**Example (Bad):**

```java
class Employee {

    Employee(String name) {}

    Employee(String name, int age) {}

    Employee(String name, int age, double salary) {}

    Employee(String name, int age,
             double salary, String department) {}

    Employee(String name, int age,
             double salary, String department,
             String address) {}
}
```

**Why is it bad?**

- Too many constructor variations.
- Difficult to understand which constructor to use.
- Adding new optional parameters increases complexity.
- Can lead to constructor ambiguity and maintenance problems.

**Better approach:** Use the Builder Pattern when an object has many optional parameters.

```java
class Employee {
    private String name;
    private int age;
    private double salary;
    private String department;

    private Employee(Builder builder) {
        this.name = builder.name;
        this.age = builder.age;
        this.salary = builder.salary;
        this.department = builder.department;
    }

    static class Builder {
        private String name;
        private int age;
        private double salary;
        private String department;

        Builder(String name) {
            this.name = name;
        }

        Builder age(int age) {
            this.age = age;
            return this;
        }

        Builder salary(double salary) {
            this.salary = salary;
            return this;
        }

        Builder department(String department) {
            this.department = department;
            return this;
        }

        Employee build() {
            return new Employee(this);
        }
    }
}
```

Object creation becomes cleaner:

```java
Employee employee = new Employee.Builder("Rahul")
        .age(25)
        .salary(50000)
        .department("IT")
        .build();
```

**Important:** Constructor overloading itself is not an anti-pattern. Excessive and confusing constructor overloads are the problem.

### 6. Golden Hammer

Golden Hammer means using a familiar technology, tool, or design pattern for every problem, even when it is not the right solution.

**Examples:**

- Using Singleton for every service.
- Using inheritance everywhere instead of considering composition.
- Using databases for situations where a simple in-memory data structure is sufficient.

**Why is it bad?**

- Forces unsuitable solutions onto different problems.
- Increases unnecessary dependencies.
- Makes the application less flexible.

**Better approach:** Select a solution based on the actual requirements rather than personal familiarity.

### 7. Overengineering

Overengineering means designing a solution with unnecessary complexity, abstractions, features, or architectural layers beyond what the actual requirements demand.

**Example:** Imagine building a simple calculator application that only needs addition and subtraction. Instead of implementing two simple operations, you introduce:

- Multiple interfaces.
- Factory and Abstract Factory patterns.
- A complex plugin architecture.
- Multiple layers of unnecessary abstraction.

**Why is it bad?**

- Increases development time.
- Makes simple functionality difficult to understand.
- Increases maintenance costs.
- Creates unnecessary complexity.

**Better approach:** Follow the principle of KISS (Keep It Simple, Stupid). Build what is required today while keeping reasonable room for future changes.

**Golden Hammer vs Overengineering:**

| Golden Hammer | Overengineering |
|---|---|
| Using the same familiar solution everywhere. | Making a solution unnecessarily complicated. |
| Problem is inappropriate tool selection. | Problem is excessive design and complexity. |
| Example: Using Singleton everywhere. | Example: Building a complex architecture for a simple calculator. |

### 8. Premature Optimization

Optimizing code before identifying an actual performance bottleneck.

**Example:** Introducing complicated caching, multithreading, and memory optimization into an application before checking whether it has any performance issues.

**Why is it bad?**

- Makes code unnecessarily complex.
- Consumes development time.
- Can introduce additional bugs.
- Optimizes things that may not need optimization.

**Better approach:** First build a correct and maintainable solution. Measure performance, identify bottlenecks, and optimize where necessary.

### 9. Circular Dependency

Occurs when two or more classes or modules directly or indirectly depend on each other.

**Example:**

```text
Class A depends on Class B
Class B depends on Class A
```

**Why is it bad?**

- Makes classes tightly coupled.
- Difficult to test independently.
- Makes modifications risky.
- Can cause initialization problems.

**Better approach:** Introduce suitable abstractions, dependency inversion, or restructure responsibilities to remove the circular dependency.

### 10. Magic Numbers

Using unexplained numeric values directly in the code instead of defining meaningful constants.

**Example (Bad):**

```java
if (age >= 18) {
    System.out.println("Eligible");
}
```

Although this example is small, the meaning of `18` is not explicitly represented.

**Better approach:**

```java
private static final int LEGAL_AGE = 18;

if (age >= LEGAL_AGE) {
    System.out.println("Eligible");
}
```

**Why is it bad?**

- Makes code less readable.
- Makes changing business rules harder.
- Makes the purpose of values unclear.

### 11. Copy-Paste Programming (DRY Violation)

Repeatedly writing the same logic in multiple places instead of extracting reusable functionality.

This violates the **DRY (Don't Repeat Yourself)** principle.

**Example (Bad):**

```java
class UserService {
    void validateUser(String email) {
        if (!email.contains("@")) {
            throw new RuntimeException("Invalid email");
        }
    }
}

class AdminService {
    void validateAdmin(String email) {
        if (!email.contains("@")) {
            throw new RuntimeException("Invalid email");
        }
    }
}
```

The same validation logic is duplicated.

**Why is it bad?**

- Changes must be made in multiple places.
- Inconsistent implementations can develop.
- Increases maintenance effort.

**Better approach:** Extract common logic into a reusable component.

```java
class EmailValidator {

    public static boolean isValid(String email) {
        return email != null && email.contains("@");
    }
}
```

Now both services can reuse the same validation logic.

**Remember:** DRY means Don't Repeat Yourself. Keep each piece of knowledge or business logic in a single authoritative place where practical.

---

## 3. Quick Revision Table

| Anti-Pattern | Main Problem | Better Approach |
|---|---|---|
| God Object | One class does everything | SRP |
| Spaghetti Code | Tangled code structure | Modular design |
| Hardcoding | Fixed values inside source code | Configuration management |
| Overuse of Getters/Setters | Weak encapsulation | Encapsulate business operations |
| Constructor Overloading Abuse | Too many constructor variations | Builder Pattern |
| Golden Hammer | Same solution for every problem | Choose appropriate tools |
| Overengineering | Unnecessary complexity | KISS |
| Premature Optimization | Optimizing without evidence | Measure first |
| Circular Dependency | Classes depend on each other | Dependency Inversion |
| Magic Numbers | Unexplained fixed values | Named constants |
| Copy-Paste Programming | Duplicate logic | DRY |

---

## 4. Important Principles to Remember

These principles help prevent many common Anti-Patterns.

### SOLID Principles

- **S – Single Responsibility:** A class should have one primary responsibility.
- **O – Open/Closed:** Open for extension, closed for modification.
- **L – Liskov Substitution:** Subtypes should be usable wherever their base types are expected.
- **I – Interface Segregation:** Prefer smaller, focused interfaces.
- **D – Dependency Inversion:** Depend on abstractions rather than concrete implementations.

### Other Important Principles

- **DRY:** Don't Repeat Yourself.
- **KISS:** Keep It Simple, Stupid.
- **YAGNI:** You Aren't Gonna Need It — don't implement functionality until it is actually needed.

---

## 5. Final Interview Takeaway

An Anti-Pattern is not necessarily code that fails immediately. It may work perfectly in the beginning, but as the application grows, it creates technical debt and makes the software harder to maintain, test, extend, and debug.

**The goal of good software design is not to use as many design patterns as possible. It is to choose the simplest appropriate solution while keeping the code maintainable, flexible, and reusable.**
