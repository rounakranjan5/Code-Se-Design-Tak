
# Memento Design Pattern (Behavioral Design Pattern)

## 1. What is the Memento Design Pattern?

The **Memento Design Pattern** allows us to capture and save an object's internal state so that we can restore it later without exposing its internal implementation.

In simple words:

**It allows us to save an object's previous state and restore it whenever required (Undo/Restore functionality).**

### Real-world examples

- Text editor: Undo the last typing operation.
- Game: Restore a previously saved game.
- Photo editor: Revert to an earlier version of an image.
- Application: Restore a previous configuration.

---

## 2. Design Problem – Without Memento Pattern

Imagine we are building a text editor.

A user types something, and we want to provide an Undo feature.

Without Memento, we might directly expose the editor's internal state and manually save and restore its fields.

### Java Implementation (Without Memento)

```java
class TextEditor {
    private String content;

    public void write(String text) {
        content = text;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }
}

public class Main {
    public static void main(String[] args) {

        TextEditor editor = new TextEditor();

        editor.write("Hello");
        System.out.println(editor.getContent());

        // Manually save state
        String backup = editor.getContent();

        editor.write("Hello World");
        System.out.println(editor.getContent());

        // Restore previous state
        editor.setContent(backup);

        System.out.println("After Undo: " + editor.getContent());
    }
}
```

**Output:**

```text
Hello
Hello World
After Undo: Hello
```

### Problems with this approach

1. Internal state is exposed through getters and setters.
2. The client is responsible for managing backups.
3. As the editor gets more complex, saving and restoring multiple fields becomes difficult.
4. The client becomes tightly coupled to the editor's internal implementation.

---

## 3. Solution – With Memento Pattern

Memento separates the responsibility of managing saved states from the actual object.

It involves three main participants:

**1. Originator – TextEditor**

The object whose state needs to be saved and restored. It creates and restores Mementos.

**2. Memento – EditorMemento**

Stores a snapshot of the Originator's state. Its contents are not directly exposed to the outside world.

**3. Caretaker – History**

Maintains saved Mementos and decides which snapshot to restore. It does not modify their contents.

### How does it work?

1. User modifies the TextEditor.
2. TextEditor creates a Memento containing its current state.
3. History (Caretaker) stores that Memento.
4. User makes further changes.
5. When Undo is requested, History returns the previous Memento.
6. TextEditor restores its state from that Memento.

---

## 4. Complete Java Implementation (With Memento)

```java
import java.util.*;

// ───────────── Memento ─────────────
class EditorMemento {
    private final String content;

    public EditorMemento(String content) {
        this.content = content;
    }

    // Accessible only to the Originator
    String getContent() {
        return content;
    }
}

// ───────────── Originator ─────────────
class TextEditor {
    private String content = "";

    public void write(String text) {
        content = text;
    }

    public void show() {
        System.out.println("Content: " + content);
    }

    // Save current state
    public EditorMemento save() {
        return new EditorMemento(content);
    }

    // Restore previous state
    public void restore(EditorMemento memento) {
        content = memento.getContent();
    }
}

// ───────────── Caretaker ─────────────
class History {
    private final Stack<EditorMemento> history = new Stack<>();

    public void save(EditorMemento memento) {
        history.push(memento);
    }

    public EditorMemento undo() {
        if (history.isEmpty()) {
            return null;
        }

        return history.pop();
    }
}

// ───────────── Main ─────────────
public class Main {
    public static void main(String[] args) {

        TextEditor editor = new TextEditor();
        History history = new History();

        editor.write("Hello");
        history.save(editor.save());

        editor.write("Hello World");
        history.save(editor.save());

        editor.write("Hello World Java");
        editor.show();

        // Undo
        editor.restore(history.undo());
        editor.show();

        // Undo again
        editor.restore(history.undo());
        editor.show();
    }
}
```

**Output:**

```text
Content: Hello World Java
Content: Hello World
Content: Hello
```

### Understanding the code

- `editor.save()` creates a snapshot of the current editor state.
- `history.save()` stores that snapshot.
- `history.undo()` retrieves the most recently saved snapshot.
- `editor.restore()` restores the editor using that snapshot.

**Important:** The Memento stores a snapshot, not a reference to the live state. For objects containing mutable fields, a proper deep copy or immutable state representation may be required.

---

## 5. UML Class Diagram

```mermaid
classDiagram
    class Originator {
        -String content
        +save() Memento
        +restore(Memento)
    }

    class Memento {
        -String content
        +getContent() String
    }

    class Caretaker {
        -Stack~Memento~ history
        +save(Memento)
        +undo() Memento
    }

    Originator ..> Memento : creates
    Originator ..> Memento : restores from
    Caretaker o--> Memento : stores
```

---

## 6. When Should We Use Memento Pattern?

Use it when:

- You need Undo/Redo functionality.
- You want to save and restore an object's previous state.
- You want to preserve encapsulation while maintaining snapshots.
- You need checkpoints in an application or game.

---

## 7. Memento vs Prototype

Both patterns involve creating copies or snapshots, but their purposes are different.

| Memento | Prototype |
|---|---|
| Saves an object's previous state. | Creates a new object by copying an existing object. |
| Mainly used for Undo/Restore. | Mainly used to avoid expensive object creation. |
| Focuses on state history. | Focuses on object cloning. |
| Example: Undo in a text editor. | Example: Cloning an NPC in a game. |

---

## 8. Important Interview Points

1. Memento is a **Behavioral Design Pattern**.
2. It captures an object's state and allows restoration later.
3. It preserves encapsulation by preventing the Caretaker from directly modifying the saved state.
4. The Originator creates and restores Mementos.
5. The Caretaker stores and manages Mementos.
6. It is commonly used for Undo/Redo and checkpoint functionality.

---

## 9. Final Interview Takeaway

The Memento Pattern allows an object to save its internal state and restore it later without exposing its internal implementation.

**Remember the three participants:**
- Originator → Creates and restores state.
- Memento → Stores the saved state.
- Caretaker → Manages saved states.
