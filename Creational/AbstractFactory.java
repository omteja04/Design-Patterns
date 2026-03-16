package Creational;

interface Button {
    void render();
}

interface Textbox {
    void render();
}

class LightButton implements Button {
    @Override
    public void render() {
        System.out.println("Rendering Light Button");
    }
}

class DarkButton implements Button {
    @Override
    public void render() {
        System.out.println("Rendering Dark Button");
    }
}

class LightTextbox implements Textbox {
    @Override
    public void render() {
        System.out.println("Rendering Light Textbox");
    }
}

class DarkTextbox implements Textbox {
    @Override
    public void render() {
        System.out.println("Rendering Dark Textbox");
    }
}

interface UIFactory {

    Button createButton();

    Textbox createTextbox();
}

class LightUIFactory implements UIFactory {
    @Override
    public Button createButton() {
        return new LightButton();
    }

    @Override
    public Textbox createTextbox() {
        return new LightTextbox();
    }
}

class DarkUIFactory implements UIFactory {
    @Override
    public Button createButton() {
        return new DarkButton();
    }

    @Override
    public Textbox createTextbox() {
        return new DarkTextbox();
    }
}

enum ThemeType {
    DARK, LIGHT
}

class UIThemeFactory {
    private UIThemeFactory() {
    }

    public static UIFactory getFactory(ThemeType theme) {
        return switch (theme) {
            case LIGHT -> new LightUIFactory();
            case DARK -> new DarkUIFactory();
        };
    }
}

class AbstractFactoryMain {
    public static void main(String[] args) {

        UIFactory factory = UIThemeFactory.getFactory(ThemeType.LIGHT);
        Button button = factory.createButton();
        Textbox textBox = factory.createTextbox();

        button.render();
        textBox.render();
    }
}
