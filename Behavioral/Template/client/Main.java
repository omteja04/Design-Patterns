package Behavioral.Template.client;

// cSpell:disable
import Behavioral.Template.posters.BahubaliPoster;
import Behavioral.Template.posters.HorrorMoviePoster;
import Behavioral.Template.posters.PushpaPoster;
import Behavioral.Template.posters.SitaRamamPoster;

public class Main {
    public static void main(String[] args) {
        HorrorMoviePoster horrorPoster = new HorrorMoviePoster();
        System.out.println("Designing Horror Movie Poster:");
        horrorPoster.designPoster();

        System.out.println("-----------------------------");

        BahubaliPoster bahubaliPoster = new BahubaliPoster();
        System.out.println("\nDesigning Bahubali Movie Poster:");
        bahubaliPoster.designPoster();

        System.out.println("-----------------------------");

        PushpaPoster pushpaPoster = new PushpaPoster();
        System.out.println("\nDesigning Pushpa Movie Poster:");
        pushpaPoster.designPoster();

        System.out.println("-----------------------------");

        SitaRamamPoster sitaRamamPoster = new SitaRamamPoster();
        System.out.println("\nDesigning Sita Ramam Movie Poster:");
        sitaRamamPoster.designPoster();

    }
}
