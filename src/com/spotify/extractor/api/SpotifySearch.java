package com.spotify.extractor.api;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class SpotifySearch {

    public String searchArtistId(String token, String artistName) throws Exception {

        String query = artistName.replace(" ", "%20");

        String url = "https://api.spotify.com/v1/search?q="
                + query
                + "&type=artist&limit=1";

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .header("Authorization", "Bearer " + token)
                .GET()
                .build();

        HttpClient client = HttpClient.newHttpClient();
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        // Extraer el ID del artista (muy manual)
        String json = response.body();

        if (!json.contains("\"id\"")) {
            throw new RuntimeException("No se encontró el artista.");
        }

        // busca la primera ocurrencia del campo "id"
        String afterId = json.substring(json.indexOf("\"id\"") + 6);
        String artistId = afterId.substring(0, afterId.indexOf("\""));

        return artistId;
    }
}
