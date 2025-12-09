package br.com.audiodesafio.utils;

import br.com.audiodesafio.models.Audio;

public class Favorite {
    public void favoriteAudio(Audio audio) {
        System.out.println(audio.getTitle() + " Foi adicionado a sua lista de favoritos!");
    }
}
