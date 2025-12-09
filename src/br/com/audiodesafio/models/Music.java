package br.com.audiodesafio.models;

import br.com.audiodesafio.contracts.Classifiable;

public class Music extends Audio implements Classifiable {
    private String genre;

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    @Override
    public void like() {
        System.out.println("Você curtiu " + getTitle());
        super.like();
    }

    @Override
    public int getClassification() {
        return getTotalLikes();
    }
}
