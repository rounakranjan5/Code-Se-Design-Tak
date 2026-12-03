package builder_with_director;

public class Main {
    public static void main(String[] args) {
         // Normal Request from Builder Directly
        HttpRequest normalRequest=new HttpRequest.Builder().withUrl("https://api.example.com")
            .withMethod("POST")
            .withHeaders("Content-Type", "application/json")
            .withHeaders("Accept", "application/json")
            .withQueryParams("key", "12345")
            .withBody("{\"name\": \"jack\"}")
            .withTimeout(60)
            .build();

        normalRequest.execute();
        System.out.println("\n----------------------------\n");

        HttpRequest getRequest = HttpRequestDirector.createGetRequest("https://api.example.com/users");
        getRequest.execute();

        System.out.println("\n----------------------------\n");

        HttpRequest postRequest = HttpRequestDirector.createPostJsonRequest(
            "https://api.example.com/users",
            "{\"name\": \"jack\", \"email\": \"jack@example.com\"}");
        postRequest.execute();

    }
}
