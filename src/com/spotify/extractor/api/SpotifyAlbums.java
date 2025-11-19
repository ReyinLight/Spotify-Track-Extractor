package com.spotify.extractor.api;


import com.spotify.extractor.api.responses.AlbumsResponse;
import com.spotify.extractor.models.Album;
import tools.jackson.databind.ObjectMapper;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.List;

public class SpotifyAlbums {

    public List<Album> getAlbumIds(String token, String artistId) throws Exception {

        String url = "https://api.spotify.com/v1/artists/"
                + artistId
                + "/albums?include_groups=album,single,appears_on,compilation&limit=50";

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .header("Authorization", "Bearer " + token)
                .GET()
                .build();

        HttpClient client = HttpClient.newHttpClient();
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        String json = response.body();

        ObjectMapper mapper = new ObjectMapper();
        AlbumsResponse albums = mapper.readValue(json, AlbumsResponse.class);

//        Separar por ID Manual
//        String[] parts = json.split("\"id\":\"");
//        String[] ids = new String[parts.length - 1];
//
//        for (int i = 1; i < parts.length; i++) {
//            String id = parts[i].substring(0, parts[i].indexOf("\""));
//            ids[i - 1] = id;
//        }

        return albums.getItems();
    }
}
