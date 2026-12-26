package simplebuilder;

public class HttpRequest {

    private final String url;
    private final String method;
    private final String body;
    private final String authToken;
    private final int connectionTimeout;
    private final int readTimeout;
    private final boolean followRedirects;

    // Only the builder can construct the product.
    private HttpRequest(Builder builder) {
        this.url = builder.url;
        this.method = builder.method;
        this.body = builder.body;
        this.authToken = builder.authToken;
        this.connectionTimeout = builder.connectionTimeout;
        this.readTimeout = builder.readTimeout;
        this.followRedirects = builder.followRedirects;
    }

    public String getUrl() {
        return url;
    }

    public String getMethod() {
        return method;
    }

    public String getBody() {
        return body;
    }

    public String getAuthToken() {
        return authToken;
    }

    public int getConnectionTimeout() {
        return connectionTimeout;
    }

    public int getReadTimeout() {
        return readTimeout;
    }

    public boolean isFollowRedirects() {
        return followRedirects;
    }

    public static class Builder {

        // Mandatory property.
        private final String url;

        // Optional properties with defaults.
        private String method = "GET";
        private String body;
        private String authToken;
        private int connectionTimeout = 5000;
        private int readTimeout = 10000;
        private boolean followRedirects = true;

        public Builder(String url) {
            this.url = url;
        }

        public Builder method(String method) {
            this.method = method;
            return this;
        }

        public Builder body(String body) {
            this.body = body;
            return this;
        }

        public Builder authToken(String authToken) {
            this.authToken = authToken;
            return this;
        }

        public Builder connectionTimeout(int connectionTimeout) {
            this.connectionTimeout = connectionTimeout;
            return this;
        }

        public Builder readTimeout(int readTimeout) {
            this.readTimeout = readTimeout;
            return this;
        }

        public Builder followRedirects(boolean followRedirects) {
            this.followRedirects = followRedirects;
            return this;
        }

        public HttpRequest build() {
            if (url == null || url.trim().isEmpty()) {
                throw new IllegalArgumentException("URL is mandatory");
            }

            if (method == null || method.trim().isEmpty()) {
                throw new IllegalArgumentException("HTTP method is mandatory");
            }

            if (connectionTimeout <= 0 || readTimeout <= 0) {
                throw new IllegalArgumentException("Timeout must be positive");
            }

            return new HttpRequest(this);
        }
    }
}
