package longconstructor;

public class Main {
    public static void main(String[] args) {

        // Simple GET: even unused properties must be supplied.
        HttpRequest getRequest = new HttpRequest(
                "https://api.example.com/users",
                "GET",
                null,
                null,
                5000,
                10000,
                true
        );

        // Authenticated POST request.
        HttpRequest postRequest = new HttpRequest(
                "https://api.example.com/users",
                "POST",
                "{\"name\":\"Aditya\"}",
                "sample-token",
                5000,
                10000,
                true
        );

        // Easily confused: which timeout is which?
        HttpRequest customRequest = new HttpRequest(
                "https://api.example.com/reports",
                "GET",
                null,
                null,
                15000,
                30000,
                false
        );

        System.out.println(getRequest.getMethod());
        System.out.println(postRequest.getMethod());
        System.out.println(customRequest.getReadTimeout());
    }
}
