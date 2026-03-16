// cSpell:disable
package Behavioral.Template.posters;

import Behavioral.Template.core.MoviePosterTemplate;

public class SitaRamamPoster extends MoviePosterTemplate {
    @Override
    protected void addBackground() {
        System.out.println("Adding a scenic background for Sita Ramam poster.");
    }

    @Override
    protected void addTitle() {
        System.out.println("Adding the title 'Sita Ramam' to the poster.");
    }

    @Override
    protected void addMainImage() {
        System.out.println("Adding the main image of the lead actors to the poster.");
    }

    @Override
    protected void addTagline() {
        System.out.println("Adding the tagline 'Yuddham tho Rasina Prema Katha' to the poster.");
    }

    @Override
    protected void addCredits() {
        System.out.println("Adding credits: Directed by Hanu Raghavapudi.");
    }
}
