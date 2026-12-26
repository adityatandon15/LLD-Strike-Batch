package simplebuilder;

public class Main {
    public static void main(String[] args) {

        // Simple GET request.
        HttpRequest getRequest = new HttpRequest.Builder(
                "https://api.example.com/users")
                .build();

        // Authenticated POST request.
        HttpRequest postRequest = new HttpRequest.Builder(
                "https://api.example.com/users")
                .method("POST")
                .body("{\"name\":\"Aditya\"}")
                .authToken("sample-token")
                .build();

        // Custom configuration.
        HttpRequest customRequest = new HttpRequest.Builder(
                "https://api.example.com/reports")
                .connectionTimeout(15000)
                .readTimeout(30000)
                .followRedirects(false)
                .build();

        System.out.println(getRequest.getMethod());
        System.out.println(postRequest.getMethod());
        System.out.println(customRequest.getReadTimeout());

        // Validation occurs before the final product is returned.
        try {
            new HttpRequest.Builder("").build();
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid request: " + e.getMessage());
        }

        // The final product has no setters.
        // getRequest.setMethod("DELETE");  // Does not compile.
    }
}
