package Behavioral.Command.domain.home;

import Behavioral.Command.core.Command;

public class LightBrightCommand implements Command {
    private Light light;

    public LightBrightCommand(Light light) {
        this.light = light;
    }

    @Override
    public void execute() {
        light.bright();
    }

    @Override
    public void undo() {
        light.dim();
    }
}
