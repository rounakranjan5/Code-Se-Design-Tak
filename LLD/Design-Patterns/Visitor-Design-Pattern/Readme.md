
# Visitor Design Pattern

## 1. What is the Visitor Design Pattern?

- **Type:** Behavioral Design Pattern
- Visitor allows us to add new operations to a group of existing classes without modifying those classes.
- It separates the operation from the objects on which the operation is performed.

**In simple words:** Instead of adding every new operation inside existing classes, we create separate Visitor classes that perform those operations.

## 2. Problem Without Visitor

Imagine a shopping cart containing different item types:

- `Book`
- `Electronics`

Now, suppose we need to perform different operations on these items:
- Calculate total price.
- Generate an invoice.
- Calculate tax.

Without Visitor, we keep adding these operations to every item class.

```java
class Book {
    double price;

    void calculateTax() { /* tax logic */ }
    void generateInvoice() { /* invoice logic */ }
}

class Electronics {
    double price;

    void calculateTax() { /* tax logic */ }
    void generateInvoice() { /* invoice logic */ }
}
```

**Problems:**
- Every new operation requires modifying existing classes.
- Different operations get mixed with the core responsibilities of the classes.
- As the number of operations increases, maintaining the classes becomes difficult.

## 3. Solution Using Visitor

Visitor moves operations into separate classes.

### Main Participants

1. **Element:** Defines an `accept()` method that accepts a Visitor.
2. **Concrete Elements:** Classes such as `Book` and `Electronics`.
3. **Visitor:** Interface defining operations for each concrete element.
4. **Concrete Visitor:** Implements those operations, such as tax calculation or invoice generation.
5. **Client:** Uses visitors with the elements.

### Java Code

```java
// Visitor interface
interface ShoppingVisitor {
    void visit(Book book);
    void visit(Electronics electronics);
}

// Element interface
interface Item {
    void accept(ShoppingVisitor visitor);
}

// Concrete Element 1
class Book implements Item {
    double price;

    Book(double price) {
        this.price = price;
    }

    @Override
    public void accept(ShoppingVisitor visitor) {
        visitor.visit(this);
    }
}

// Concrete Element 2
class Electronics implements Item {
    double price;

    Electronics(double price) {
        this.price = price;
    }

    @Override
    public void accept(ShoppingVisitor visitor) {
        visitor.visit(this);
    }
}

// Concrete Visitor 1
class TaxVisitor implements ShoppingVisitor {

    @Override
    public void visit(Book book) {
        System.out.println("Book Tax: " + book.price * 0.05);
    }

    @Override
    public void visit(Electronics electronics) {
        System.out.println("Electronics Tax: " + electronics.price * 0.18);
    }
}

// Concrete Visitor 2
class InvoiceVisitor implements ShoppingVisitor {

    @Override
    public void visit(Book book) {
        System.out.println("Book Invoice: " + book.price);
    }

    @Override
    public void visit(Electronics electronics) {
        System.out.println("Electronics Invoice: " + electronics.price);
    }
}

// Client
public class Main {
    public static void main(String[] args) {

        Item[] items = {
            new Book(1000),
            new Electronics(20000)
        };

        ShoppingVisitor taxVisitor = new TaxVisitor();
        ShoppingVisitor invoiceVisitor = new InvoiceVisitor();

        for (Item item : items) {
            item.accept(taxVisitor);
            item.accept(invoiceVisitor);
        }
    }
}
```

### How Does It Work?

1. The client calls `item.accept(visitor)`.
2. The concrete element receives the visitor.
3. Inside `accept()`, `visitor.visit(this)` is called.
4. Java selects the appropriate overloaded `visit()` method based on the actual element type.
5. The visitor performs the operation without placing that operation inside the element class.

**Important:** This is called **Double Dispatch**. The operation is selected using both the concrete Visitor type and the concrete Element type.

## 4. UML Diagram

```mermaid
classDiagram
    class Item {
        <<interface>>
        +accept(ShoppingVisitor)
    }

    class Book {
        +accept(ShoppingVisitor)
    }

    class Electronics {
        +accept(ShoppingVisitor)
    }

    class ShoppingVisitor {
        <<interface>>
        +visit(Book)
        +visit(Electronics)
    }

    class TaxVisitor {
        +visit(Book)
        +visit(Electronics)
    }

    class InvoiceVisitor {
        +visit(Book)
        +visit(Electronics)
    }

    Item <|.. Book
    Item <|.. Electronics
    ShoppingVisitor <|.. TaxVisitor
    ShoppingVisitor <|.. InvoiceVisitor
    Book ..> ShoppingVisitor : accepts
    Electronics ..> ShoppingVisitor : accepts
```

## 5. When to Use Visitor?

Use Visitor when:

- You have a relatively stable set of element classes.
- You need to add multiple new operations without modifying those classes.
- Operations are complex and should be separated from the elements.

**Real-world examples:**
- Compilers performing operations on Abstract Syntax Trees (ASTs).
- Exporting object structures into XML or JSON.
- Performing analysis on different types of document elements.

## 6. Advantages

- Adds new operations without modifying existing element classes.
- Separates operations from the objects they operate on.
- Keeps operation-specific logic organized in separate Visitor classes.

## 7. Disadvantages

- Adding a new element type requires updating the Visitor interface and all its concrete visitors.
- Can introduce many Visitor classes when there are numerous operations.
- Less suitable when the element hierarchy changes frequently.

## 8. Visitor vs Strategy

| Visitor | Strategy |
|---|---|
| Adds operations to different object types. | Provides interchangeable algorithms. |
| Uses `accept()` and `visit()` (Double Dispatch). | Uses composition and a common strategy interface. |
| Useful when element types are stable but operations change. | Useful when an algorithm needs to be selected or changed. |

## 9. Interview Key Points

- Visitor is a **Behavioral Design Pattern**.
- It separates operations from the objects on which they operate.
- Its key mechanism is **Double Dispatch**.
- Adding a new operation is easy: create another Concrete Visitor.
- Adding a new element type is difficult because every Visitor must support it.

## 10. One-Line Interview Answer

Visitor is a behavioral design pattern that lets us add new operations to an existing object structure without modifying its element classes, using Double Dispatch to select the appropriate operation.
