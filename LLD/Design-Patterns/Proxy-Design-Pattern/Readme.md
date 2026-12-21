
# Proxy Design Pattern

## 1. What is Proxy?

Proxy is a **Structural Design Pattern** that provides a substitute or placeholder object to control access to another object.

Instead of accessing the real object directly, the client interacts with a Proxy that performs additional operations before forwarding the request.

**In simple words:** A Proxy acts as a middleman between the client and the actual object, controlling how and when the actual object is accessed.

## 2. Real-World Example

Consider a security guard at an office entrance.

- Visitors approach the security guard instead of directly entering the office.
- The guard checks their identity and permissions.
- Only authorized visitors are allowed inside.

Here:
- Security Guard = Proxy
- Actual Office = Real Object
- Visitor = Client

The security guard controls access to the actual office.

## 3. Problem Without Proxy

Suppose we have a document system where users can access sensitive documents.

Without Proxy, the client directly accesses the real document.

```java
class RealDocument {
    private String fileName;

    public RealDocument(String fileName) {
        this.fileName = fileName;
    }

    public void display() {
        System.out.println("Displaying document: " + fileName);
    }
}

public class Main {
    public static void main(String[] args) {

        RealDocument document =
            new RealDocument("Confidential.pdf");

        // Anyone can access the document
        document.display();
    }
}
```

### Problems

- No access control before displaying sensitive documents.
- Every client can directly access the real object.
- Security checks may get duplicated across different clients.
- Expensive objects may be created even when they are never used.

## 4. Solution Using Proxy

Introduce a Proxy that implements the same interface as the real object.

The client interacts with the Proxy, which decides whether and when to forward the request to the real object.

### Java Implementation

```java
// Subject Interface
interface Document {
    void display();
}

// Real Subject
class RealDocument implements Document {

    private String fileName;

    public RealDocument(String fileName) {
        this.fileName = fileName;
        loadFromDisk();
    }

    private void loadFromDisk() {
        System.out.println("Loading document: " + fileName);
    }

    @Override
    public void display() {
        System.out.println("Displaying document: " + fileName);
    }
}

// Proxy
class DocumentProxy implements Document {

    private RealDocument realDocument;
    private String fileName;
    private String userRole;

    public DocumentProxy(String fileName, String userRole) {
        this.fileName = fileName;
        this.userRole = userRole;
    }

    @Override
    public void display() {

        if (!userRole.equals("ADMIN")) {
            System.out.println("Access Denied!");
            return;
        }

        // Create real object only when required
        if (realDocument == null) {
            realDocument = new RealDocument(fileName);
        }

        realDocument.display();
    }
}

// Client
public class Main {
    public static void main(String[] args) {

        Document userDocument =
            new DocumentProxy("Confidential.pdf", "USER");

        Document adminDocument =
            new DocumentProxy("Confidential.pdf", "ADMIN");

        userDocument.display();

        adminDocument.display();
    }
}
```

### Output

```text
Access Denied!
Loading document: Confidential.pdf
Displaying document: Confidential.pdf
```

## 5. How Does It Work?

1. Client requests an operation through the Proxy.
2. Proxy receives the request instead of the Real Subject.
3. Proxy performs the required checks or additional operations.
4. If access is allowed, it forwards the request to the Real Subject.
5. Real Subject performs the actual operation.

**The client uses the same interface whether it interacts with the Proxy or the Real Subject.**

## 6. Types of Proxy

There are three important types commonly discussed in interviews:

### A. Protection Proxy

Controls access to the Real Subject based on permissions or authorization.

**Example:** A document system where only administrators can access confidential files.

```java
class ProtectionProxy implements Document {

    private RealDocument document;
    private String role;

    public ProtectionProxy(String fileName, String role) {
        this.document = new RealDocument(fileName);
        this.role = role;
    }

    @Override
    public void display() {
        if (role.equals("ADMIN")) {
            document.display();
        } else {
            System.out.println("Access Denied!");
        }
    }
}
```

**Purpose:** Controls WHO can access the object.

### B. Virtual Proxy

Controls access to an expensive object by delaying its creation until it is actually needed.

**Example:** Loading a high-resolution image only when the user opens it.

```java
// Subject
interface Image {
    void display();
}

// Real Subject
class RealImage implements Image {

    private String fileName;

    public RealImage(String fileName) {
        this.fileName = fileName;
        loadImage();
    }

    private void loadImage() {
        System.out.println("Loading high-resolution image: " + fileName);
    }

    @Override
    public void display() {
        System.out.println("Displaying image: " + fileName);
    }
}

// Virtual Proxy
class ImageProxy implements Image {

    private RealImage realImage;
    private String fileName;

    public ImageProxy(String fileName) {
        this.fileName = fileName;
    }

    @Override
    public void display() {

        // Create the expensive object only when required
        if (realImage == null) {
            realImage = new RealImage(fileName);
        }

        realImage.display();
    }
}

// Client
public class Main {
    public static void main(String[] args) {

        Image image = new ImageProxy("landscape.jpg");

        System.out.println("Image object created.");
        System.out.println("User requests image.");

        image.display();

        System.out.println("User requests image again.");

        image.display();
    }
}
```

**Output:**

```text
Image object created.
User requests image.
Loading high-resolution image: landscape.jpg
Displaying image: landscape.jpg
User requests image again.
Displaying image: landscape.jpg
```

**Purpose:** Controls WHEN the expensive object is created.

### C. Remote Proxy

Provides a local representative for an object that exists in another process or on another machine.

The client interacts with the local Proxy as if it were communicating with a normal object. The Proxy handles remote communication.

**Example:** A client accessing a payment service hosted on a remote server.

```java
// Subject
interface PaymentService {
    void makePayment(double amount);
}

// Remote Service (on server)
class RemotePaymentService implements PaymentService {

    @Override
    public void makePayment(double amount) {
        System.out.println(
            "Payment of ₹" + amount + " processed on remote server."
        );
    }
}

// Remote Proxy (on client side)
class PaymentServiceProxy implements PaymentService {

    @Override
    public void makePayment(double amount) {

        System.out.println("Connecting to payment server...");

        // Represents remote communication.
        // A real implementation would use HTTP, RPC, RMI, etc.
        RemotePaymentService remoteService =
            new RemotePaymentService();

        remoteService.makePayment(amount);
    }
}

// Client
public class Main {
    public static void main(String[] args) {

        PaymentService payment =
            new PaymentServiceProxy();

        payment.makePayment(500);
    }
}
```

**Output:**

```text
Connecting to payment server...
Payment of ₹500.0 processed on remote server.
```

**Note:** This is a simplified illustration of the Remote Proxy concept. A real Remote Proxy would communicate with an actual remote server using a network protocol rather than directly creating the service locally.

**Purpose:** Controls HOW a client accesses an object located remotely.

## 7. Comparison of Proxy Types

| Proxy Type | Main Purpose | Example |
|---|---|---|
| Protection Proxy | Controls who can access an object. | Accessing confidential documents. |
| Virtual Proxy | Delays expensive object creation. | Loading large images on demand. |
| Remote Proxy | Represents an object located remotely. | Accessing a remote payment service. |

## 8. UML Diagram

```mermaid
classDiagram
    class Subject {
        <<interface>>
        +request()
    }

    class RealSubject {
        +request()
    }

    class Proxy {
        -RealSubject realSubject
        +request()
    }

    class Client

    Subject <|.. RealSubject
    Subject <|.. Proxy
    Proxy --> RealSubject : controls access to
    Client --> Subject : uses
```

## 9. When to Use Proxy?

Use Proxy when:

- You need to control access to an object.
- Object creation is expensive and should be delayed.
- The actual object exists on a remote machine.
- You need to add logging, caching, authorization, or other access-related behavior without modifying the Real Subject.

**Real-world use cases:**
- Lazy loading in ORM frameworks.
- Remote service communication.
- Access control for sensitive resources.
- Caching frequently requested results.
- Logging and monitoring method calls.

## 10. Important Interview Points

- Proxy is a Structural Design Pattern.
- It provides a substitute for the actual object.
- Proxy and Real Subject generally implement the same interface.
- Proxy controls access to the Real Subject.
- Protection Proxy handles authorization.
- Virtual Proxy handles lazy initialization.
- Remote Proxy represents an object in another process or machine.
- Proxy can also provide caching, logging, and other access-related functionality.

## 11. Proxy vs Decorator

| Proxy | Decorator |
|---|---|
| Controls access to an object. | Adds responsibilities or behavior to an object. |
| Focuses on managing access to the Real Subject. | Focuses on extending functionality. |
| Often manages object creation, access, or remote communication. | Wraps an object to add additional behavior. |
| Example: Access-controlled document. | Example: Adding milk and sugar to coffee. |

## 12. One-Line Interview Answer

Proxy is a structural design pattern that provides a substitute object to control access to the actual object, commonly used for protection, lazy initialization, and remote access.
