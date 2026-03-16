package Behavioral.Template.posters;

import Behavioral.Template.core.MoviePosterTemplate;

public class HorrorMoviePoster extends MoviePosterTemplate {
    @Override
    protected void addBackground() {
        System.out.println("Adding a dark and eerie background.");
    }

    @Override
    protected void addTitle() {
        System.out.println("Adding a spooky title with dripping blood effect.");
    }

    @Override
    protected void addMainImage() {
        System.out.println("Adding a terrifying main image of a haunted house.");
    }

    @Override
    protected void addTagline() {
        System.out.println("Adding a chilling tagline: 'You won't survive the night!'");
    }

}
