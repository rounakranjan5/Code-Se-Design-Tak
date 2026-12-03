package simple_builder;

public class Main {

    public static void main(String[] args) {

        HttpRequest httpRequest=new HttpRequest.Builder()
            .withBody("{\"name\": \"Triple H\"}")
            .withHeaders("X-API-KEY","abcd")
            .withQueryParams("filter","topIndianRated")
            .withMethod("POST")
            .withTimeout(60)
            .build();

        httpRequest.execute();

    }



}
