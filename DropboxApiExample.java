import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class DropboxApiExample {

    public static void main(String[] args) throws Exception {
        String accessToken = System.getenv("DROPBOX_ACCESS_TOKEN");
        if (accessToken == null || accessToken.isBlank()) {
            accessToken = System.getProperty("dropbox.token", "");
        }
        if (accessToken.isBlank()) {
            throw new IllegalStateException(
                    "No access token found. Set env var DROPBOX_ACCESS_TOKEN");
        }
        String url = "https://api.dropboxapi.com/2/team/get_info";

        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .header("Authorization", "Bearer " + accessToken)
                .POST(HttpRequest.BodyPublishers.noBody())
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        System.out.println("HTTP Status: " + response.statusCode());
        System.out.println("Response Body:");
        System.out.println(response.body());
    }
}
