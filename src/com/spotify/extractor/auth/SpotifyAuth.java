package com.spotify.extractor.auth;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Base64;

public class SpotifyAuth {

    private final String clientId;
    private final String clientSecret;

    public SpotifyAuth(String clientId, String clientSecret) {
        this.clientId = clientId;
        this.clientSecret = clientSecret;
    }

    public String generateToken() throws Exception {

        String authString = clientId + ":" + clientSecret;
        String encodedAuth = Base64.getEncoder().encodeToString(authString.getBytes());

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("https://accounts.spotify.com/api/token"))
                .header("Authorization", "Basic " + encodedAuth)
                .header("Content-Type", "application/x-www-form-urlencoded")
                .POST(HttpRequest.BodyPublishers.ofString("grant_type=client_credentials"))
                .build();

        HttpClient client = HttpClient.newHttpClient();
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());


        // Guardar token en archivo
//        Path destino = Paths.get("respuesta.json");
//        HttpResponse<Path> responseFile =
//                client.send(request, HttpResponse.BodyHandlers.ofFile(destino));

//        System.out.println("TOKEN RAW RESPONSE:");
//        System.out.println(response.body());

        // EXTRAER EL TOKEN DEL JSON
        String json = response.body();
        String token = json.substring(json.indexOf("access_token") + 15);
        token = token.substring(0, token.indexOf("\""));

        return token;
    }
}
