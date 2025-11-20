package com.spotify.extractor.api.responses;

import com.spotify.extractor.models.Track;

import java.util.List;

public class TracksResponse {

    List<Track> items;

    public List<Track> getTracks() {
        return tracks;
    }

    public void setTracks(List<Track> tracks) {
        this.tracks = tracks;
    }

    List<Track> tracks;

    public List<Track> getItems() {
        return items;
    }

    public void setItems(List<Track> items) {
        this.items = items;
    }
}
