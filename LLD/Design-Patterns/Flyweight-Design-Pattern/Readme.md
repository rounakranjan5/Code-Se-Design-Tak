
# Flyweight Design Pattern

## 1. What is Flyweight?

Flyweight is a **Structural Design Pattern** that reduces memory usage by sharing common object data instead of creating separate copies for every object.

It separates object data into:

- **Intrinsic State:** Data that is common and can be shared between objects.
- **Extrinsic State:** Data that varies for each object and is supplied from outside.

**In simple words:** Instead of creating thousands of objects containing duplicate data, create and reuse shared objects.

## 2. Real-World Example

Consider a game containing 10,000 trees.

Every tree has:
- Name
- Color
- Texture
- Position (x, y)

Most trees share the same name, color, and texture, but their positions differ.

Creating 10,000 separate objects with all these properties wastes memory.

Instead:
- Share tree type, color, and texture.
- Store each tree's position separately.

## 3. Problem Without Flyweight

```java
class Tree {
    private String name;
    private String color;
    private String texture;
    private int x;
    private int y;

    public Tree(String name, String color, String texture, int x, int y) {
        this.name = name;
        this.color = color;
        this.texture = texture;
        this.x = x;
        this.y = y;
    }

    public void draw() {
        System.out.println(name + " at (" + x + ", " + y + ")");
    }
}

public class Main {
    public static void main(String[] args) {
        Tree t1 = new Tree("Oak", "Green", "OakTexture", 10, 20);
        Tree t2 = new Tree("Oak", "Green", "OakTexture", 30, 40);
        Tree t3 = new Tree("Oak", "Green", "OakTexture", 50, 60);

        t1.draw();
        t2.draw();
        t3.draw();
    }
}
```

### Problems

- Every tree stores duplicate name, color, and texture data.
- Large numbers of objects consume unnecessary memory.
- Common data is repeatedly created instead of shared.

## 4. Solution Using Flyweight

We separate the shared data from the unique data.

### Intrinsic State
- Name
- Color
- Texture

### Extrinsic State
- X coordinate
- Y coordinate

### Java Implementation

```java
// Flyweight
class TreeType {
    private final String name;
    private final String color;
    private final String texture;

    public TreeType(String name, String color, String texture) {
        this.name = name;
        this.color = color;
        this.texture = texture;
    }

    public void draw(int x, int y) {
        System.out.println(
            name + " at (" + x + ", " + y + ")" +
            " | Color: " + color +
            " | Texture: " + texture
        );
    }
}

// Flyweight Factory
import java.util.HashMap;
import java.util.Map;

class TreeFactory {
    private static final Map<String, TreeType> treeTypes = new HashMap<>();

    public static TreeType getTreeType(
        String name, String color, String texture
    ) {
        String key = name + "-" + color + "-" + texture;

        if (!treeTypes.containsKey(key)) {
            treeTypes.put(key, new TreeType(name, color, texture));
        }

        return treeTypes.get(key);
    }
}

// Context: stores extrinsic state
class Tree {
    private final int x;
    private final int y;
    private final TreeType type;

    public Tree(int x, int y, TreeType type) {
        this.x = x;
        this.y = y;
        this.type = type;
    }

    public void draw() {
        type.draw(x, y);
    }
}

// Client
public class Main {
    public static void main(String[] args) {

        TreeType oak = TreeFactory.getTreeType(
            "Oak", "Green", "OakTexture"
        );

        Tree t1 = new Tree(10, 20, oak);
        Tree t2 = new Tree(30, 40, oak);
        Tree t3 = new Tree(50, 60, oak);

        t1.draw();
        t2.draw();
        t3.draw();

        System.out.println(oak == t1Type(t2));
    }

    private static TreeType t1Type(Tree tree) {
        // Only for illustration; normally expose no internal state.
        return TreeFactory.getTreeType("Oak", "Green", "OakTexture");
    }
}
```

**Note:** The final identity check is only illustrative; the factory itself guarantees that the same key returns the shared `TreeType`. It can be omitted from a production implementation.

## 5. How Does It Work?

1. Client requests a tree type from `TreeFactory`.
2. Factory checks whether that tree type already exists.
3. If it exists, the factory returns the existing object.
4. Otherwise, it creates and stores a new `TreeType`.
5. Each `Tree` object stores its own position and a reference to the shared `TreeType`.
6. When drawing, the tree passes its position to the shared object.

**Result:** Many trees share one `TreeType` object instead of creating duplicate type data.

## 6. UML Diagram

```mermaid
classDiagram
    class TreeType {
        -String name
        -String color
        -String texture
        +draw(x, y)
    }

    class TreeFactory {
        -Map treeTypes
        +getTreeType(name, color, texture) TreeType
    }

    class Tree {
        -int x
        -int y
        -TreeType type
        +draw()
    }

    TreeFactory --> TreeType : creates / reuses
    Tree --> TreeType : shares
```

## 7. When to Use Flyweight?

Use Flyweight when:

- A large number of similar objects need to be created.
- Many objects contain repeated data.
- Memory consumption is becoming a concern.
- Shared data can be separated from object-specific data.

**Real-world use cases:**
- Game development: trees, bullets, particles, and objects in a large world.
- Text editors: characters sharing font and formatting information.
- Graphics applications: repeated icons and shapes.
- Browser rendering: sharing reusable style or resource data.

## 8. Important Interview Points

- Flyweight is a Structural Design Pattern.
- Its main goal is to reduce memory consumption.
- Intrinsic state is shared.
- Extrinsic state is supplied externally.
- Flyweight Factory manages the creation and reuse of shared objects.
- Shared intrinsic state should ideally be immutable or safely managed.
- Flyweight is useful when many objects share common data.

## 9. Flyweight vs Prototype

| Flyweight | Prototype |
|---|---|
| Shares existing objects. | Creates new objects by cloning existing ones. |
| Focuses on reducing memory usage. | Focuses on avoiding expensive initialization. |
| Separates intrinsic and extrinsic state. | Copies an existing object's state. |
| Multiple clients can reference the same shared object. | Each clone is generally a separate object. |

**Easy way to remember:**

- Prototype: Instead of building an object from scratch, clone an existing one.
- Flyweight: Instead of creating duplicate objects, share the common object.

## 10. Flyweight vs Singleton

| Flyweight | Singleton |
|---|---|
| Shares multiple objects based on common intrinsic state. | Ensures one instance of a class. |
| Can have multiple shared instances for different keys. | Has one instance per defined singleton scope. |
| Focuses on memory optimization. | Focuses on controlling instance creation. |

## 11. One-Line Interview Answer

Flyweight is a structural design pattern that reduces memory usage by sharing common intrinsic state among multiple objects while keeping their unique extrinsic state separate.
