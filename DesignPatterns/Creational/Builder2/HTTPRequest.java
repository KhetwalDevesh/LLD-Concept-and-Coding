package DesignPatterns.Creational.Builder2;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class HTTPRequest {
    private final String url;
    private final String method;
    private final Map<String, String> headers;
    private final String body;
    private final int timeoutSeconds;

    private HTTPRequest(RequestBuilder builder) {
        this.url = builder.url;
        this.method = builder.method;
        this.headers = Collections.unmodifiableMap(new HashMap<>(builder.headers));
        this.body = builder.body;
        this.timeoutSeconds = builder.timeoutSeconds;
    }

    public String getUrl() {
        return url;
    }

    public String getMethod() {
        return method;
    }

    public Map<String, String> getHeaders() {
        return headers;
    }

    public String getBody() {
        return body;
    }

    public int getTimeoutSeconds() {
        return timeoutSeconds;
    }

    @Override
    public String toString() {
        return "HTTPRequest{url='" + url + "', method='" + method + "', headers=" + headers + ", body='" + body
                + "', timeoutSeconds=" + timeoutSeconds + "}";
    }

    public static class RequestBuilder {
        private String url;
        private String method;
        private final Map<String, String> headers = new HashMap<>();
        private String body;
        private int timeoutSeconds = 30;

        public RequestBuilder url(String url) {
            this.url = url;
            return this;
        }

        public RequestBuilder method(String method) {
            this.method = method;
            return this;
        }

        public RequestBuilder header(String key, String value) {
            this.headers.put(key, value);
            return this;
        }

        public RequestBuilder body(String body) {
            this.body = body;
            return this;
        }

        public RequestBuilder timeout(int timeoutSeconds) {
            this.timeoutSeconds = timeoutSeconds;
            return this;
        }

        public HTTPRequest build() {
            if (url == null || url.isBlank()) {
                throw new IllegalStateException("url is required");
            }
            if (method == null || method.isBlank()) {
                throw new IllegalStateException("method is required");
            }
            if (timeoutSeconds <= 0) {
                throw new IllegalStateException("timeout must be > 0");
            }
            return new HTTPRequest(this);
        }
    }

    public static void main(String[] args) {
        String token = "Bearer abc123";
        String json = "{\"name\":\"Devesh\"}";

        HTTPRequest req = new HTTPRequest.RequestBuilder()
                .url("https://api.com/users")
                .method("POST")
                .header("Authorization", token)
                .body(json)
                .timeout(30)
                .build();
        System.out.println(req);
    }

}
