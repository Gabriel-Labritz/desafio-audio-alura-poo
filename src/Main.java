import br.com.audiodesafio.utils.Classification;
import br.com.audiodesafio.models.Music;
import br.com.audiodesafio.models.PodCast;
import br.com.audiodesafio.utils.Favorite;

public class Main {
    public static void main(String[] args) {
        Music music = new Music();
        PodCast podCast = new PodCast();
        Classification classification = new Classification();
        Favorite favorite = new Favorite();

        music.setTitle("In The End");
        music.setAuthor("Linkin Park");
        music.setReleaseYear(2000);
        music.setDuration(3);
        music.setGenre("Rap Rock");

        classification.verifyClassification(music);
        music.play();
        music.like();

        String musicInfos = String.format("""
                %s
                Autor: %s
                Duração: %d minutos
                Ano de Lançamento: %d
                Gênero: %s
                Total de curtidas: %d
                Total de reproduções: %d
                """,
                music.getTitle(),
                music.getAuthor(),
                music.getDuration(),
                music.getReleaseYear(),
                music.getGenre(),
                music.getTotalLikes(),
                music.getTotalReproductions()
        );

        System.out.println(musicInfos);
        favorite.favoriteAudio(music);

        System.out.println("--------------");

        podCast.setTitle("Teorias para o final de Stranger Things");
        podCast.setAuthor("Peewee Cast");
        podCast.setReleaseYear(2025);
        podCast.setDuration(30);
        podCast.setTheme("Teoria");

        classification.verifyClassification(podCast);
        podCast.play();
        podCast.like();

        String podCastInfos = String.format("""
                %s
                Autor: %s
                Duração: %d minutos
                Ano de Lançamento: %d
                Tema: %s
                Total de curtidas: %d
                Total de reproduções: %d
                """,
                podCast.getTitle(),
                podCast.getAuthor(),
                podCast.getDuration(),
                podCast.getReleaseYear(),
                podCast.getTheme(),
                podCast.getTotalLikes(),
                podCast.getTotalReproductions()
        );
        System.out.println(podCastInfos);
    }
}
