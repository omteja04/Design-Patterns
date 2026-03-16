// cSpell:disable
package Behavioral.Template.posters;

import Behavioral.Template.core.MoviePosterTemplate;

public class BahubaliPoster extends MoviePosterTemplate {
    @Override
    protected void addBackground() {
        System.out.println("Adding a majestic background with mountains and rivers.");
    }

    @Override
    protected void addTitle() {
        System.out.println("Adding the title 'Bahubali' in bold letters.");
    }

    @Override
    protected void addMainImage() {
        System.out.println("Adding the main image of Bahubali holding a sword.");
    }

    @Override
    protected void addTagline() {
        System.out.println("Adding the tagline: 'The Beginning'");
    }

    @Override
    protected void addCredits() {
        System.out.println("Adding credits: Directed by S.S. Rajamouli.");
    }
}
