package setters;

public class Main {
    public static void main(String[] args) {

        // Simple GET request.
        HttpRequest getRequest = new HttpRequest();
        getRequest.setUrl("https://api.example.com/users");

        // Authenticated POST request.
        HttpRequest postRequest = new HttpRequest();
        postRequest.setUrl("https://api.example.com/users");
        postRequest.setMethod("POST");
        postRequest.setBody("{\"name\":\"Aditya\"}");
        postRequest.setAuthToken("sample-token");

        // Custom configuration.
        HttpRequest customRequest = new HttpRequest();
        customRequest.setUrl("https://api.example.com/reports");
        customRequest.setConnectionTimeout(15000);
        customRequest.setReadTimeout(30000);
        customRequest.setFollowRedirects(false);

        System.out.println(getRequest.getMethod());
        System.out.println(postRequest.getMethod());
        System.out.println(customRequest.getReadTimeout());

        // Problem 1: incomplete object is possible.
        HttpRequest incompleteRequest = new HttpRequest();
        incompleteRequest.setMethod("POST");
        System.out.println("Incomplete URL: " + incompleteRequest.getUrl());

        // Problem 2: configured object remains mutable.
        getRequest.setMethod("DELETE");
        System.out.println("Modified method: " + getRequest.getMethod());
    }
}
