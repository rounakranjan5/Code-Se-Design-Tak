
# Template Method Design Pattern

## 1. What is Template Method?

Template Method is a **Behavioral Design Pattern** that defines the skeleton of an algorithm in a parent class while allowing subclasses to override specific steps without changing the overall algorithm structure.

**In simple words:** The parent class defines the overall workflow, and child classes provide their own implementations for certain steps.

## 2. Real-World Example

Consider preparing different types of beverages.

The general process is:

1. Boil water.
2. Brew the beverage.
3. Pour it into a cup.
4. Add condiments.

For tea:
- Brew using tea leaves.
- Add lemon or sugar.

For coffee:
- Brew using coffee powder.
- Add milk or sugar.

The overall preparation process remains the same, but certain steps differ.

## 3. Problem Without Template Method

Suppose we have separate classes for preparing tea and coffee.

Both classes implement almost the same preparation workflow.

```java
class Tea {

    public void prepare() {
        System.out.println("Boiling water");
        System.out.println("Steeping tea leaves");
        System.out.println("Pouring into cup");
        System.out.println("Adding lemon");
    }
}

class Coffee {

    public void prepare() {
        System.out.println("Boiling water");
        System.out.println("Brewing coffee powder");
        System.out.println("Pouring into cup");
        System.out.println("Adding milk");
    }
}

public class Main {
    public static void main(String[] args) {

        new Tea().prepare();
        System.out.println();

        new Coffee().prepare();
    }
}
```

### Problems

- Common workflow is duplicated across classes.
- Changing the preparation sequence requires modifying multiple classes.
- Subclasses can accidentally implement steps in different orders.
- Maintaining common algorithm logic becomes difficult.

## 4. Solution Using Template Method

Create an abstract parent class that defines the fixed algorithm.

Subclasses implement only the steps that vary.

### Java Implementation

```java
// Abstract Class
abstract class Beverage {

    // Template Method
    // Defines the fixed algorithm structure
    public final void prepare() {

        boilWater();
        brew();
        pourIntoCup();
        addCondiments();
    }

    private void boilWater() {
        System.out.println("Boiling water");
    }

    // Steps implemented by subclasses
    protected abstract void brew();

    private void pourIntoCup() {
        System.out.println("Pouring into cup");
    }

    protected abstract void addCondiments();
}

// Concrete Class
class Tea extends Beverage {

    @Override
    protected void brew() {
        System.out.println("Steeping tea leaves");
    }

    @Override
    protected void addCondiments() {
        System.out.println("Adding lemon");
    }
}

// Concrete Class
class Coffee extends Beverage {

    @Override
    protected void brew() {
        System.out.println("Brewing coffee powder");
    }

    @Override
    protected void addCondiments() {
        System.out.println("Adding milk");
    }
}

// Client
public class Main {
    public static void main(String[] args) {

        Beverage tea = new Tea();
        tea.prepare();

        System.out.println();

        Beverage coffee = new Coffee();
        coffee.prepare();
    }
}
```

### Output

```text
Boiling water
Steeping tea leaves
Pouring into cup
Adding lemon

Boiling water
Brewing coffee powder
Pouring into cup
Adding milk
```

## 5. How Does It Work?

1. The abstract parent class defines the overall algorithm through `prepare()`.
2. The template method calls the steps in a fixed sequence.
3. Common steps are implemented directly in the parent class.
4. Variable steps are declared as abstract methods.
5. Subclasses override those methods with their own implementations.
6. When the client calls `prepare()`, the parent class controls the workflow while the overridden subclass methods execute.

**The parent class controls the algorithm; subclasses customize individual steps.**

## 6. UML Diagram

```mermaid
classDiagram
    class Beverage {
        <<abstract>>
        +prepare()
        -boilWater()
        #brew()*
        -pourIntoCup()
        #addCondiments()*
    }

    class Tea {
        +brew()
        +addCondiments()
    }

    class Coffee {
        +brew()
        +addCondiments()
    }

    Beverage <|-- Tea
    Beverage <|-- Coffee
```

## 7. Important Concept: Hook Methods

A Hook is an optional method defined in the parent class that subclasses can override if required.

For example, some beverages may not need condiments.

```java
abstract class Beverage {

    public final void prepare() {
        boilWater();
        brew();
        pourIntoCup();

        if (customerWantsCondiments()) {
            addCondiments();
        }
    }

    private void boilWater() {
        System.out.println("Boiling water");
    }

    protected abstract void brew();

    private void pourIntoCup() {
        System.out.println("Pouring into cup");
    }

    protected abstract void addCondiments();

    // Hook method
    protected boolean customerWantsCondiments() {
        return true;
    }
}
```

A subclass can override the hook to return `false` and skip the optional step.

**Difference:**
- Abstract method: Subclass must implement it.
- Hook method: Subclass may override it; the parent provides a default implementation.

## 8. When to Use Template Method?

Use Template Method when:

- Multiple classes follow the same overall algorithm.
- Some steps are common while others vary.
- You want to avoid duplicating workflow logic.
- You want the parent class to enforce a fixed sequence of operations.

**Real-world use cases:**
- Data processing pipelines.
- Report generation.
- Payment processing workflows.
- Authentication workflows.
- Beverage preparation.
- Framework lifecycle methods.

## 9. Important Interview Points

- Template Method is a Behavioral Design Pattern.
- Defines the skeleton of an algorithm in a parent class.
- Subclasses customize selected steps.
- Uses inheritance to vary parts of an algorithm.
- The template method is commonly declared `final` to prevent subclasses from changing the algorithm's sequence.
- Abstract methods represent mandatory customizable steps.
- Hook methods represent optional customizable steps.
- Follows the Hollywood Principle: "Don't call us, we'll call you."

## 10. Template Method vs Strategy

| Template Method | Strategy |
|---|---|
| Defines an algorithm's structure in a parent class. | Encapsulates algorithms in separate strategy classes. |
| Uses inheritance. | Uses composition. |
| Subclasses override selected steps. | Client or Context selects a strategy. |
| Overall algorithm structure remains fixed. | Entire algorithm can be replaced. |
| Example: Tea and coffee preparation workflow. | Example: Selecting UPI or Card payment. |

## 11. One-Line Interview Answer

Template Method is a behavioral design pattern that defines the skeleton of an algorithm in a parent class while allowing subclasses to customize specific steps without changing the overall algorithm structure.
