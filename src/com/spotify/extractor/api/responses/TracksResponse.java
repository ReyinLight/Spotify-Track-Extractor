package com.spotify.extractor.api.responses;

import com.spotify.extractor.models.Track;

import java.util.List;

public class TracksResponse {

    List<Track> items;

    public List<Track> getItems() {
        return items;
    }

    public void setItems(List<Track> items) {
        this.items = items;
    }
}
