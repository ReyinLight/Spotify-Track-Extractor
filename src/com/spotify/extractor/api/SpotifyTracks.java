package com.spotify.extractor.api;

import com.spotify.extractor.api.responses.TracksResponse;
import com.spotify.extractor.models.Track;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class SpotifyTracks {

    public List<Track> getTracksFromAlbum(String token, String albumId) throws Exception {

        String url = "https://api.spotify.com/v1/albums/"
                + albumId
                + "/tracks?limit=50";

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .header("Authorization", "Bearer " + token)
                .header("Accept", "application/json")
                .GET()
                .build();

        HttpClient client = HttpClient.newHttpClient();
        HttpResponse<String> response =
                client.send(request, HttpResponse.BodyHandlers.ofString());

        String json = response.body();

        ObjectMapper mapper = new ObjectMapper();
        TracksResponse tracks = mapper.readValue(json, TracksResponse.class);


        return tracks.getItems();
    }

    public List<Track> obtenerPopularidad(String token, List<Track> tracks) throws Exception {

        String ids =tracks.stream()
                .map(Track::getId)
                .collect(Collectors.joining(","));

        String url = "https://api.spotify.com/v1/tracks?ids="
                + ids;

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .header("Authorization", "Bearer " + token)
                .header("Accept", "application/json")
                .GET()
                .build();

        HttpClient client = HttpClient.newHttpClient();
        HttpResponse<String> response =
                client.send(request, HttpResponse.BodyHandlers.ofString());

        String json = response.body();

        ObjectMapper mapper = new ObjectMapper();
        TracksResponse tracksResponse = mapper.readValue(json, TracksResponse.class);

        List<Track> tracksPopularity = tracksResponse.getTracks();

        for(Track track : tracks){
            track.setPopularity(
                    tracksPopularity.stream()
                            .filter(p -> p.getId().equals(track.getId()))
                            .findFirst()
                            .map(Track::getPopularity)
                            .orElse(0)
            );
        }

        for(int i = 0 ; i < tracks.size(); i++)
            tracks.get(i).setPopularity(tracksPopularity.get(i).getPopularity());

        return tracks;
    }

    @Deprecated
    public List<Track> parseTracks(String json) {
        List<Track> list = new ArrayList<>();

        if (!json.contains("\"items\":")) {
            return list; // no hay items, devolver vacío sin romper
        }

        // cortar SOLO el bloque "items"
        String itemsBlock = json.split("\"items\":")[1];

        // proteger en caso de que "items" esté vacío
        if (!itemsBlock.contains("]")) {
            return list;
        }

        itemsBlock = itemsBlock.substring(0, itemsBlock.indexOf("]"));

        // dividir cada track por '{'
        String[] parts = itemsBlock.split("\\{");

        for (String p : parts) {

            // ignorar bloques que NO sean tracks reales
            if (!p.contains("\"id\"")) continue;
            if (!p.contains("\"name\"")) continue;
            if (!p.contains("\"track_number\"")) continue;

            try {
                String id = p.split("\"id\":\"")[1].split("\"")[0];
                String name = p.split("\"name\":\"")[1].split("\"")[0];
                int trackNumber = Integer.parseInt(
                        p.split("\"track_number\":")[1].split(",")[0]
                );

                //list.add(new Track(id, name, trackNumber));

            } catch (Exception ignored) {
                // si algo falla en este bloque, se ignora el track y se sigue
            }
        }

        return list;
    }
}
