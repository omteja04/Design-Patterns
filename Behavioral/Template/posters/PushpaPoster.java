// cSpell:disable
package Behavioral.Template.posters;

import Behavioral.Template.core.MoviePosterTemplate;

public class PushpaPoster extends MoviePosterTemplate {
    @Override
    protected void addBackground() {
        System.out.println("Adding a rustic village background.");
    }

    @Override
    protected void addTitle() {
        System.out.println("Adding the title 'Pushpa: The Rise'.");
    }

    @Override
    protected void addMainImage() {
        System.out.println("Adding the main image of Pushpa Raj.");
    }

    @Override
    protected void addTagline() {
        System.out.println("Adding the tagline 'Taggedhe le'.");
    }

    @Override
    protected void addCredits() {
        System.out.println("Adding credits: Directed by Sukumar.");
    }

}
