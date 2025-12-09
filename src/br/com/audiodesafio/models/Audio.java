package br.com.audiodesafio.models;

public class Audio {
    private String title;
    private String author;
    private int duration;
    private int releaseYear;
    private int totalLikes;
    private int totalReproductions;

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    public int getReleaseYear() {
        return releaseYear;
    }

    public void setReleaseYear(int releaseYear) {
        this.releaseYear = releaseYear;
    }

    public int getTotalLikes() {
        return totalLikes;
    }

    public int getTotalReproductions() {
        return totalReproductions;
    }

    public void like() {
        totalLikes++;
    }

    public void play() {
        totalReproductions++;
    }
}
