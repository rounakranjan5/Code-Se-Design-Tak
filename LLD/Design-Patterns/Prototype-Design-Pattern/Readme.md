
# Prototype Design Pattern

## 1. What is Prototype?

Prototype is a **Creational Design Pattern** that creates new objects by copying an existing object instead of constructing them from scratch.

**In simple words:** If creating an object is expensive, create it once and use it as a template to make copies whenever needed.

## 2. Real-World Example

Consider a game where multiple NPCs (Non-Player Characters) have the same initial configuration.

Each NPC has:
- Name
- Health
- Attack
- Defense

Instead of initializing every NPC from scratch, create one template NPC and clone it whenever a new NPC is needed.

The cloned NPCs can then be customized independently.

## 3. Problem Without Prototype

Suppose creating an NPC requires expensive initialization.

```java
class NPCCharacter {
    private String name;
    private int health;
    private int attack;
    private int defense;

    public NPCCharacter(String name, int health, int attack, int defense) {
        this.name = name;
        this.health = health;
        this.attack = attack;
        this.defense = defense;

        // Expensive initialization
        System.out.println("Setting up NPC: " + name);
    }
}

public class Main {
    public static void main(String[] args) {

        NPCCharacter npc1 =
            new NPCCharacter("Warrior", 100, 20, 10);

        NPCCharacter npc2 =
            new NPCCharacter("Warrior", 100, 20, 10);

        NPCCharacter npc3 =
            new NPCCharacter("Warrior", 100, 20, 10);
    }
}
```

### Problems

- The same initialization logic executes repeatedly.
- Creating objects can become expensive.
- Duplicate configuration is repeated.
- Changes to the initial configuration must be maintained in multiple places.

## 4. Solution Using Prototype

Instead of repeatedly constructing objects, create one prototype and clone it.

### Java Implementation

```java
// Prototype
class NPCCharacter implements Cloneable {

    private String name;
    private int health;
    private int attack;
    private int defense;

    public NPCCharacter(String name, int health, int attack, int defense) {
        this.name = name;
        this.health = health;
        this.attack = attack;
        this.defense = defense;

        System.out.println("Setting up template NPC: " + name);
    }

    // Copy constructor
    public NPCCharacter(NPCCharacter other) {
        this.name = other.name;
        this.health = other.health;
        this.attack = other.attack;
        this.defense = other.defense;

        System.out.println("Cloning NPC: " + name);
    }

    @Override
    public NPCCharacter clone() {
        return new NPCCharacter(this);
    }

    public void display() {
        System.out.println(
            name + " | Health: " + health +
            " | Attack: " + attack +
            " | Defense: " + defense
        );
    }
}

// Client
public class Main {
    public static void main(String[] args) {

        // Create the original prototype
        NPCCharacter warriorTemplate =
            new NPCCharacter("Warrior", 100, 20, 10);

        // Create copies from the prototype
        NPCCharacter warrior1 = warriorTemplate.clone();
        NPCCharacter warrior2 = warriorTemplate.clone();
        NPCCharacter warrior3 = warriorTemplate.clone();

        warrior1.display();
        warrior2.display();
        warrior3.display();
    }
}
```

### Output

```text
Setting up template NPC: Warrior
Cloning NPC: Warrior
Cloning NPC: Warrior
Cloning NPC: Warrior
Warrior | Health: 100 | Attack: 20 | Defense: 10
Warrior | Health: 100 | Attack: 20 | Defense: 10
Warrior | Health: 100 | Attack: 20 | Defense: 10
```

## 5. How Does It Work?

1. Create an original object that acts as the prototype.
2. The prototype contains the initial configuration.
3. When a new object is required, call `clone()`.
4. The clone method creates a new object by copying the prototype's state.
5. The new object can be customized independently.

**Instead of repeating expensive initialization, we reuse an existing object's configuration.**

## 6. Understanding `clone()` and `this`

Consider:

```java
@Override
public NPCCharacter clone() {
    return new NPCCharacter(this);
}
```

Here:

- `clone()` is the method responsible for creating a copy.
- `this` refers to the current object on which `clone()` was called.
- `new NPCCharacter(this)` passes the current object to the copy constructor.
- The copy constructor copies the fields into a new object.

For example:

```java
NPCCharacter warrior2 = warriorTemplate.clone();
```

This effectively calls:

```java
new NPCCharacter(warriorTemplate);
```

**Important:** `this` is the original object being copied, not the newly created object.

## 7. UML Diagram

```mermaid
classDiagram
    class Cloneable {
        <<interface>>
    }

    class NPCCharacter {
        -String name
        -int health
        -int attack
        -int defense
        +NPCCharacter(NPCCharacter)
        +clone() NPCCharacter
    }

    class Main {
        +main(String[])
    }

    Cloneable <|.. NPCCharacter
    Main --> NPCCharacter : clones prototype
```

## 8. Shallow Copy vs Deep Copy

This is an important Prototype interview concept.

### Shallow Copy

- Copies primitive fields and object references.
- If two objects share a mutable referenced object, changes through one reference can affect the other.

### Deep Copy

- Copies the object and its nested mutable objects.
- The copied object has independent nested objects.

Example:

```java
class Address {
    String city;

    Address(String city) {
        this.city = city;
    }
}

class Person {
    String name;
    Address address;

    // Shallow copy
    Person(Person other) {
        this.name = other.name;
        this.address = other.address;
    }
}
```

Here, both Person objects refer to the same Address object.

For a deep copy, create a new Address:

```java
Person(Person other) {
    this.name = other.name;
    this.address = new Address(other.address.city);
}
```

**Remember:** Shallow copy shares nested object references; deep copy creates independent copies of nested mutable objects.

## 9. When to Use Prototype?

Use Prototype when:

- Object creation is expensive.
- Many objects need similar initial configurations.
- You want to avoid repeating complex initialization.
- You need copies of existing objects with slight modifications.

**Real-world use cases:**
- Game character templates.
- Document templates.
- Cloning preconfigured UI components.
- Copying configuration objects.
- Creating objects from existing templates.

## 10. Important Interview Points

- Prototype is a Creational Design Pattern.
- It creates objects by copying existing objects.
- It avoids repeating object initialization.
- `clone()` is commonly used to implement the pattern in Java.
- Java's `Cloneable` is a marker interface.
- The default `Object.clone()` performs a shallow copy.
- Deep copying may be necessary when objects contain mutable nested objects.
- A copy constructor is another way to implement cloning; it does not require `Cloneable`.

## 11. Prototype vs Factory

| Prototype | Factory |
|---|---|
| Creates objects by copying existing objects. | Creates objects by delegating construction to a factory. |
| Uses an existing object as a template. | Uses creation logic to decide which object to create. |
| Useful when initialization is expensive. | Useful when object creation needs to be centralized or abstracted. |

## 12. Prototype vs Flyweight

| Prototype | Flyweight |
|---|---|
| Creates separate copies of an existing object. | Shares common objects among multiple clients. |
| Focuses on object creation. | Focuses on memory optimization. |
| Each clone is generally independently modifiable. | Shared intrinsic state should not be independently modified. |

## 13. One-Line Interview Answer

Prototype is a creational design pattern that creates new objects by copying existing prototype objects instead of constructing them from scratch.
