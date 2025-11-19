package com.spotify.extractor.api.responses;

import com.spotify.extractor.models.Album;

import java.util.List;

public class AlbumsResponse {

    String href;
    int limit;
    List<Album> items;


    public String getHref() {
        return href;
    }

    public void setHref(String href) {
        this.href = href;
    }

    public int getLimit() {
        return limit;
    }

    public void setLimit(int limit) {
        this.limit = limit;
    }

    public List<Album> getItems() {
        return items;
    }

    public void setItems(List<Album> items) {
        this.items = items;
    }
}
