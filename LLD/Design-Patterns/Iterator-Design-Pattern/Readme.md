
# Iterator Design Pattern

## 1. What is Iterator?

Iterator is a **Behavioral Design Pattern** that provides a standard way to access elements of a collection sequentially without exposing the collection's internal data structure.

**In simple words:** It allows us to traverse a collection without worrying about whether the collection is an ArrayList, LinkedList, or another data structure.

## 2. Real-World Example

Consider a TV remote.

- You press the Next button to move to the next channel.
- You don't need to know how channels are internally stored.
- The remote handles the navigation.

Similarly, an Iterator lets us move through a collection without knowing its internal implementation.

## 3. Problem Without Iterator

Suppose we have different collections, such as an array and an ArrayList.

Each collection has a different way of accessing elements.

```java
import java.util.*;

class Main {
    public static void main(String[] args) {

        String[] names = {"Rahul", "Aman", "Ravi"};

        // Traversing an array
        for (int i = 0; i < names.length; i++) {
            System.out.println(names[i]);
        }

        List<String> students = new ArrayList<>();
        students.add("Rahul");
        students.add("Aman");
        students.add("Ravi");

        // Traversing an ArrayList
        for (int i = 0; i < students.size(); i++) {
            System.out.println(students.get(i));
        }
    }
}
```

### Problems

- Client needs to know how each collection works.
- Different data structures may require different traversal logic.
- Traversal logic can become tightly coupled to the collection.
- Changing the internal data structure may require changing client code.

## 4. Solution Using Iterator

Iterator provides a common interface for traversing different collections.

Instead of accessing elements directly, the client uses:

- `hasNext()` – Checks whether another element exists.
- `next()` – Returns the next element.

### Java Implementation

```java
import java.util.*;

// Iterator Interface
interface MyIterator<T> {
    boolean hasNext();
    T next();
}

// Aggregate Interface
interface MyCollection<T> {
    MyIterator<T> createIterator();
}

// Concrete Iterator
class StudentIterator implements MyIterator<String> {

    private final String[] students;
    private int position = 0;

    public StudentIterator(String[] students) {
        this.students = students;
    }

    @Override
    public boolean hasNext() {
        return position < students.length;
    }

    @Override
    public String next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }

        return students[position++];
    }
}

// Concrete Aggregate
class StudentCollection implements MyCollection<String> {

    private final String[] students;

    public StudentCollection(String[] students) {
        this.students = students;
    }

    @Override
    public MyIterator<String> createIterator() {
        return new StudentIterator(students);
    }
}

// Client
public class Main {
    public static void main(String[] args) {

        StudentCollection collection =
            new StudentCollection(
                new String[]{"Rahul", "Aman", "Ravi"}
            );

        MyIterator<String> iterator = collection.createIterator();

        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }
    }
}
```

### Output

```text
Rahul
Aman
Ravi
```

## 5. How Does It Work?

1. Client asks the collection to create an iterator.
2. Collection returns a `StudentIterator`.
3. Iterator maintains the current position.
4. `hasNext()` checks whether another element is available.
5. `next()` returns the current element and advances the position.
6. Traversal continues until `hasNext()` returns false.

**The client does not need to know how the collection stores its elements.**

## 6. UML Diagram

```mermaid
classDiagram
    class MyIterator {
        <<interface>>
        +hasNext()
        +next()
    }

    class StudentIterator {
        -String[] students
        -int position
        +hasNext()
        +next()
    }

    class MyCollection {
        <<interface>>
        +createIterator()
    }

    class StudentCollection {
        -String[] students
        +createIterator()
    }

    MyIterator <|.. StudentIterator
    MyCollection <|.. StudentCollection
    StudentCollection ..> StudentIterator : creates
```

## 7. When to Use Iterator?

Use Iterator when:

- You want to traverse a collection without exposing its internal structure.
- You want a common traversal interface for different collections.
- You want to separate traversal logic from collection logic.
- You need different ways to traverse a collection, such as forward or reverse traversal.

**Real-world use cases:**
- Java Collections Framework (`ArrayList`, `LinkedList`, `HashSet`).
- Database result traversal.
- File system traversal.
- Tree and graph traversal.

## 8. Important Interview Points

- Iterator is a Behavioral Design Pattern.
- It separates traversal logic from the collection.
- It hides the internal representation of a collection.
- `hasNext()` checks for another element.
- `next()` returns the next element.
- Different iterators can provide different traversal strategies.
- Java provides the built-in `Iterator` interface in `java.util`.

### Java's Built-in Iterator

```java
List<String> names = List.of("Rahul", "Aman", "Ravi");

Iterator<String> iterator = names.iterator();

while (iterator.hasNext()) {
    System.out.println(iterator.next());
}
```

Java's enhanced for-loop also uses the `Iterable` mechanism internally:

```java
for (String name : names) {
    System.out.println(name);
}
```

## 9. Iterator vs Iterable

| Iterator | Iterable |
|---|---|
| Represents the mechanism for traversing elements. | Represents an object that can provide an iterator. |
| Provides `hasNext()` and `next()`. | Provides `iterator()`. |
| Maintains traversal state. | Allows clients to obtain an iterator. |

## 10. Iterator vs Enumeration

| Iterator | Enumeration |
|---|---|
| Modern traversal interface. | Legacy traversal interface. |
| Provides `hasNext()` and `next()`. | Provides `hasMoreElements()` and `nextElement()`. |
| Supports optional `remove()`. | Does not support removal. |

## 11. One-Line Interview Answer

Iterator is a behavioral design pattern that provides a standard way to traverse elements of a collection sequentially without exposing its internal representation.
