
package step_builder;

import java.util.HashMap;
import java.util.Map;

public class HttpRequest {

    private String url;
    private String method;
    private Map<String, String> headers;
    private Map<String, String> queryParams;
    private String body;
    private int timeout;

    private HttpRequest() {
        headers = new HashMap<>();
        queryParams = new HashMap<>();
        body = "";
    }

    public void execute() {
        System.out.println("Executing " + method + " request to " + url);

        if (!queryParams.isEmpty()) {
            System.out.println("--- Query Params ---");
            for (Map.Entry<String, String> entry : queryParams.entrySet()) {
                System.out.println(entry.getKey() + " " + entry.getValue());
            }
        }

        if (!headers.isEmpty()) {
            System.out.println("--- Headers ---");
            for (Map.Entry<String, String> entry : headers.entrySet()) {
                System.out.println(entry.getKey() + " " + entry.getValue());
            }
        }

        if (!body.isEmpty()) {
            System.out.println("--- Body ---");
            System.out.println(body);
        }

        System.out.println("Timeout : " + timeout);
    }

    interface UrlStep {
        MethodStep withUrl(String url);
    }

    interface MethodStep {
        OptionalStep withMethod(String method);
    }

    interface OptionalStep {
        OptionalStep withHeader(String key, String value);
        OptionalStep withQueryParam(String key, String value);
        OptionalStep withBody(String body);
        OptionalStep withTimeout(int timeout);
        HttpRequest build();
    }

    static class HttpRequestStepBuilder
            implements UrlStep, MethodStep, OptionalStep {

        private HttpRequest req;

        private HttpRequestStepBuilder() {
            req = new HttpRequest();
        }

        public MethodStep withUrl(String url) {
            req.url = url;
            return this;
        }

        public OptionalStep withMethod(String method) {
            req.method = method;
            return this;
        }

        public OptionalStep withHeader(String key, String value) {
            req.headers.put(key, value);
            return this;
        }

        public OptionalStep withQueryParam(String key, String value) {
            req.queryParams.put(key, value);
            return this;
        }

        public OptionalStep withBody(String body) {
            req.body = body;
            return this;
        }

        public OptionalStep withTimeout(int timeout) {
            req.timeout = timeout;
            return this;
        }

        public HttpRequest build() {
            if (req.url == null || req.url.isEmpty()) {
                throw new IllegalStateException("URL cannot be empty");
            }

            if (req.method == null || req.method.isEmpty()) {
                throw new IllegalStateException("Method cannot be empty");
            }

            return req;
        }

        public static UrlStep getBuilder() {
            return new HttpRequestStepBuilder();
        }
    }
}
