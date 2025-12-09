package br.com.audiodesafio.utils;

import br.com.audiodesafio.contracts.Classifiable;

public class Classification {
    public void verifyClassification(Classifiable classifiable) {
        if (classifiable.getClassification() >= 1000) {
            System.out.println("Em alta!");
        } else if (classifiable.getClassification() >= 200) {
            System.out.println("Você pode gostar de ouvir!");
        } else {
            System.out.println("Experimente as com menos destaques.");
        }
    }
}
