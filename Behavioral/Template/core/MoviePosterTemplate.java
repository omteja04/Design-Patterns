// cSpell:disable
package Behavioral.Template.core;

public abstract class MoviePosterTemplate {
    public final void designPoster() {
        addBackground();
        addTitle();
        addMainImage();
        addTagline();
        addCredits();
    }

    protected abstract void addBackground();

    protected abstract void addTitle();

    protected abstract void addMainImage();

    protected abstract void addTagline();

    protected void addCredits() {
        System.out.println("Adding credits to the poster.");
    }
}
