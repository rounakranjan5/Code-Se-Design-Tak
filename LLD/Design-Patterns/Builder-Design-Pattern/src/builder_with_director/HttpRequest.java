package builder_with_director;

import java.util.HashMap;
import java.util.Map;

public class HttpRequest {

    private String url;
    private String method;
    private Map<String,String> headers;
    private Map<String,String> queryParams;
    private String body;
    private int timeout;

    private HttpRequest(){
        headers=new HashMap<>();
        queryParams=new HashMap<>();
        body="";
    }


    public void execute(){
        System.out.println("Executing " + method + " request to " + url);

        if (!queryParams.isEmpty()){
            System.out.println("--- Query Params ---");
            for (Map.Entry<String,String> entry : queryParams.entrySet()){
                System.out.println(entry.getKey()+" "+entry.getValue());
            }
        }

        if (!headers.isEmpty()){
            System.out.println("--- Headers ---");
            for (Map.Entry<String,String> entry : headers.entrySet()){
                System.out.println(entry.getKey()+" "+entry.getValue());
            }
        }

        if (!body.isEmpty()){
            System.out.println("--- Body ---");
            System.out.println(body);
        }

        System.out.println("Timeout : "+timeout);


    }

    public static class Builder{

        HttpRequest req;

        public Builder() {
            this.req = new HttpRequest();
        }

        public HttpRequest.Builder withUrl(String url){
            req.url=url;
            return this;
        }

        public HttpRequest.Builder withMethod(String method){
            req.method=method;
            return this;
        }

        public HttpRequest.Builder withTimeout(int timeout){
            req.timeout=timeout;
            return this;
        }

        public HttpRequest.Builder withBody(String body){
            req.body=body;
            return this;
        }

        public HttpRequest.Builder withHeaders(String key, String value){
            req.headers.put(key,value);
            return this;
        }

        public HttpRequest.Builder withQueryParams(String key, String value){
            req.queryParams.put(key, value);
            return this;
        }

        public HttpRequest build(){

            // validations can be added here before the final build

            if (req.url==null || req.url.isEmpty()){
                System.out.println("Url cant be null or Blank");
            }


            return req;

        }

    }



}
