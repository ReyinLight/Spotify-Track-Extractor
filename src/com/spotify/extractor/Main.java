package com.spotify.extractor;

import com.spotify.extractor.api.Config;
import com.spotify.extractor.api.SpotifyAlbums;
import com.spotify.extractor.api.SpotifySearch;
import com.spotify.extractor.api.SpotifyTracks;
import com.spotify.extractor.auth.SpotifyAuth;
import com.spotify.extractor.models.Album;
import com.spotify.extractor.models.Track;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        try {

            // -----------------------------
            // 1. AUTENTICACIÓN
            // -----------------------------
            SpotifyAuth auth = new SpotifyAuth(
                    Config.get("client_id"),
                    Config.get("client_secret")
            );

            String token = auth.generateToken();
            System.out.println("TOKEN OBTENIDO");


            // -----------------------------
            // 2. BUSCAR ARTISTA
            // -----------------------------
            SpotifySearch search = new SpotifySearch();
            String artistId = search.searchArtistId(token, "If These Trees Could Talk");

            System.out.println("\nARTIST ID:");
            System.out.println(artistId);

            // -----------------------------
            // 3. SACAR TODOS LOS ÁLBUMES
            // -----------------------------
            SpotifyAlbums albums = new SpotifyAlbums();
            List<Album> albumIds = albums.getAlbumIds(token, artistId);


            // Imprimir albumes ids
            System.out.println("\nSe encontraron " + albumIds.size() + " álbumes.");
            albumIds.stream()
                    .map(a -> a.getName())
                    .forEach(System.out::println);


            // -----------------------------
            // 4. SACAR TODAS LAS TRACKS
            // -----------------------------
            SpotifyTracks tracks = new SpotifyTracks();

            for (Album album : albumIds) {
                album.setItems(tracks.getTracksFromAlbum(token, album.getId()));
            }


            // -----------------------------
            // 5. RESULTADOS
            // -----------------------------
            long totalTracks = albumIds.stream()
                    .flatMap(a -> a.getItems().stream())
                    .count();
            System.out.println("\nTOTAL TRACKS ENCONTRADAS: " + totalTracks);

            // (solo para verificar)
            for (Album album : albumIds) {
                System.out.println(album.getName());
                for (Track track : album.getItems()) {
                    System.out.println(track.toString());
                }
                System.out.println();
            }


        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
