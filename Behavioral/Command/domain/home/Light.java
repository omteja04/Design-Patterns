package Behavioral.Command.domain.home;

public class Light {
    void on() {
        System.out.println("The light is ON");
    }

    void off() {
        System.out.println("The light is OFF");
    }

    void dim() {
        System.out.println("The light is DIMMED");
    }

    void bright() {
        System.out.println("The light is BRIGHTENED");
    }
}
