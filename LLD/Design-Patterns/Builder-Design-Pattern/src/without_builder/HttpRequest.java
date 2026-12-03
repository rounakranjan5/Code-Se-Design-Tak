package without_builder;

import java.util.Map;

class HttpRequest {

    private String url;
    private String method;
    private Map<String,String> headers;
    private Map<String,String> queryParams;
    private String body;
    private int timeout;

    // constructor telescoping/overloading

    // 1 arg constructor
    public HttpRequest(String url) {
        this.url = url;
    }


    // 2 arg constructor
    public HttpRequest(String url, String method) {
        this.url = url;
        this.method = method;
    }

    // 3 arg constructor
    public HttpRequest(String url, String method, Map<String, String> headers) {
        this.url = url;
        this.method = method;
        this.headers = headers;
    }

    // 4 arg constructor
    public HttpRequest(String url, String method, Map<String, String> headers, Map<String, String> queryParams) {
        this.url = url;
        this.method = method;
        this.headers = headers;
        this.queryParams = queryParams;
    }

    // 5 srg constructor
    public HttpRequest(String url, String method, Map<String, String> headers, Map<String, String> queryParams, String body) {
        this.url = url;
        this.method = method;
        this.headers = headers;
        this.queryParams = queryParams;
        this.body = body;
    }


    // 6 arg constructor
    public HttpRequest(String url, String method, Map<String, String> headers, Map<String, String> queryParams, String body, int timeout) {
        this.url = url;
        this.method = method;
        this.headers = headers;
        this.queryParams = queryParams;
        this.body = body;
        this.timeout = timeout;
    }


    // setters -> leads to mutability

    public void setUrl(String url) {
        this.url = url;
    }

    public void setMethod(String method) {
        this.method = method;
    }

    public void setHeaders(Map<String, String> headers) {
        this.headers = headers;
    }

    public void setQueryParams(Map<String, String> queryParams) {
        this.queryParams = queryParams;
    }

    public void setBody(String body) {
        this.body = body;
    }

    public void setTimeout(int timeout) {
        this.timeout = timeout;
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

}
