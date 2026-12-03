package step_builder;

public class Main {

    public static void main(String[] args) {
        HttpRequest request = HttpRequest.HttpRequestStepBuilder
                .getBuilder()
                .withUrl("https://api.example.com/users")
                .withMethod("POST")
                .withHeader("Content-Type", "application/json")
                .withQueryParam("page", "1")
                .withBody("{\"name\":\"Jack\"}")
                .withTimeout(5000)
                .build();

        request.execute();

        HttpRequest request2 = HttpRequest.HttpRequestStepBuilder
                .getBuilder()
                .withUrl("https://api.example.com/users")
                .withMethod("GET")
                .withTimeout(2000)
                .build();

        request2.execute();
    }

}
