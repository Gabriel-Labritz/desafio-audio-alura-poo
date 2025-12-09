package br.com.audiodesafio.models;

import br.com.audiodesafio.contracts.Classifiable;

public class PodCast extends Audio implements Classifiable {
    private String theme;

    public String getTheme() {
        return theme;
    }

    public void setTheme(String theme) {
        this.theme = theme;
    }

    @Override
    public int getClassification() {
        return getTotalReproductions();
    }
}
