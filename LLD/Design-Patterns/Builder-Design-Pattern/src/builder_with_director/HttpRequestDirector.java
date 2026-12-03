package builder_with_director;

public class HttpRequestDirector {

    public static HttpRequest createGetRequest(String url){
        return new HttpRequest.Builder().withUrl(url).withMethod("GET").build();
    }

    public static HttpRequest createPostJsonRequest(String url,String postBody){

        return new HttpRequest.Builder().withUrl(url).withMethod("POST").withHeaders("Content-Type", "application/json").withHeaders("Accept", "application/json").withBody(postBody).build();

    }


}
