package longconstructor;

public class HttpRequest {

    private final String url;
    private final String method;
    private final String body;
    private final String authToken;
    private final int connectionTimeout;
    private final int readTimeout;
    private final boolean followRedirects;

    // The client has to pass every property, including optional ones.
    public HttpRequest(String url, String method,
                       String body, String authToken,
                       int connectionTimeout, int readTimeout,
                       boolean followRedirects) {
        this.url = url;
        this.method = method;
        this.body = body;
        this.authToken = authToken;
        this.connectionTimeout = connectionTimeout;
        this.readTimeout = readTimeout;
        this.followRedirects = followRedirects;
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
}
