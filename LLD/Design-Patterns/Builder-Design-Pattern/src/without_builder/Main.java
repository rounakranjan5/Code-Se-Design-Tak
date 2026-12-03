package without_builder;

public class Main {
    public static void main(String[] args) {
        // Using constructors (telescoping constructor problem)
        HttpRequest request1 = new HttpRequest("https://api.example.com");
        HttpRequest request2 = new HttpRequest("https://api.example.com", "POST");

        // Using setters (mutable object problem)
        HttpRequest request3 = new HttpRequest("https://api.example.com");
        request3.setMethod("POST");
        request3.setBody("{\"name\": \"Triple H\"}");
        request3.setTimeout(60);

        // The problem: what if we forgot to set an important field?
        request3.execute();
    }
}
