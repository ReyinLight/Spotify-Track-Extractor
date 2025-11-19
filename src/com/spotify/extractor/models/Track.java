package com.spotify.extractor.models;

import com.fasterxml.jackson.annotation.JsonProperty;

public class Track {

    private String id;
    private String name;

    @JsonProperty("track_number")
    private int trackNumber;
    private int popularity; // lo llenaremos después


    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getTrackNumber() {
        return trackNumber;
    }

    public int getPopularity() {
        return popularity;
    }

    public void setPopularity(int popularity) {
        this.popularity = popularity;
    }

    @Override
    public String toString() {
        return trackNumber + ". " + name;
    }


    public void setId(String id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setTrackNumber(int trackNumber) {
        this.trackNumber = trackNumber;
    }
}
