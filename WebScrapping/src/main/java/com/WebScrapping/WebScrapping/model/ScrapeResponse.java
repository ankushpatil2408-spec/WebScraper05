package com.WebScrapping.WebScrapping.model;

import java.util.List;

public class ScrapeResponse {
    private List<String> images;
    private List<String> videos;
    private List<String> links;

    public List<String> getImages() {
        return images;
    }

    public void setImages(List<String> images) {
        this.images = images;
    }

    public List<String> getVideo() {
        return videos;
    }

    public void setVideo(List<String> video) {
        this.videos = video;
    }

    public List<String> getLinks() {
        return links;
    }

    public void setLinks(List<String> links) {
        this.links = links;
    }

}
